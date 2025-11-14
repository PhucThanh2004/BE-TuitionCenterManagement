package net.javaguides.project_backend.service;

import net.javaguides.project_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Lớp nội bộ để lưu OTP (thay thế object otpStore[email] = { otp, expiry })
    private static class OtpRecord {
        String otp;
        long expiry;

        OtpRecord(String otp, long expiry) {
            this.otp = otp;
            this.expiry = expiry;
        }
    }

    // Thay thế cho const otpStore = {}; (dùng ConcurrentHashMap để an toàn luồng)
    private final Map<String, OtpRecord> otpStore = new ConcurrentHashMap<>();
    
    // Thay thế cho 'pendingEmailUpdates'
    private final Map<Integer, String> pendingEmailUpdates = new ConcurrentHashMap<>();

    private final long OTP_EXPIRY_MS = 5 * 60 * 1000; // 5 phút

    // Gửi OTP để đổi email
    public void sendOtpForEmailChange(String email) {
        String otp = generateOtp();
        otpStore.put(email, new OtpRecord(otp, System.currentTimeMillis() + OTP_EXPIRY_MS));
        sendEmail(email, "Email Change OTP", "Mã OTP để đổi email là: " + otp);
    }
    
    // Gửi OTP để reset password
    public void sendPasswordResetOtp(String email) {
        userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Email không tồn tại trong hệ thống."));
        
        String otp = generateOtp();
        otpStore.put(email, new OtpRecord(otp, System.currentTimeMillis() + OTP_EXPIRY_MS));
        sendEmail(email, "Password Reset OTP", "Mã OTP để reset mật khẩu của bạn là: " + otp);
    }

    // Kiểm tra OTP (dùng chung)
    public void checkOtp(String email, String otp) {
        OtpRecord record = otpStore.get(email);
        if (record == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Chưa có OTP cho email này.");
        }
        if (!record.otp.equals(otp)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "OTP không đúng.");
        }
        if (System.currentTimeMillis() > record.expiry) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "OTP đã hết hạn.");
        }
    }
    
    // Xác thực OTP và reset password
    public void verifyOtpAndResetPassword(String email, String otp, String newPassword) {
        checkOtp(email, otp); // Kiểm tra OTP trước

        // Hash mật khẩu mới
        String hashedPassword = passwordEncoder.encode(newPassword);
        
        int updatedRows = userRepository.updatePasswordByEmail(email, hashedPassword);
        if (updatedRows == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy user để cập nhật mật khẩu.");
        }
        
        otpStore.remove(email); // Xóa OTP sau khi dùng
    }

    // --- Helper cho logic đổi Email ---
    
    public void storePendingEmailUpdate(Integer userId, String newEmail) {
        pendingEmailUpdates.put(userId, newEmail);
    }

    public String getPendingEmail(Integer userId) {
        return pendingEmailUpdates.get(userId);
    }

    public void clearPendingUpdate(Integer userId, String email) {
        pendingEmailUpdates.remove(userId);
        otpStore.remove(email); // Xóa OTP sau khi đổi email thành công
    }

    // --- Helpers ---
    private String generateOtp() {
        // Tạo OTP 6 chữ số
        return String.valueOf(new Random().nextInt(900000) + 100000);
    }

    private void sendEmail(String to, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("lathanhbatri2020@gmail.com"); // Cấu hình trong application.properties
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            mailSender.send(message);
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi gửi email: " + e.getMessage());
        }
    }
}