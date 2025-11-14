package net.javaguides.project_backend.service;

import net.javaguides.project_backend.dto.UpdateProfileResponseDTO;
import net.javaguides.project_backend.model.UserModel;
import net.javaguides.project_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OtpService otpService;
    
    @Autowired
    private FileStorageService fileStorageService;

    // Tương đương hàm getUserById
    public UserModel getUserById(Integer userId) {
        // findById trả về Optional, dùng orElseThrow để xử lý nếu không tìm thấy
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy người dùng"));
    }

    // Tương đương hàm updateUserProfile
    public UpdateProfileResponseDTO updateUserProfile(Integer userId, UserModel data) {
        UserModel user = getUserById(userId); // Kiểm tra user tồn tại

        // Xử lý logic đổi email
        if (data.getEmail() != null && !data.getEmail().equalsIgnoreCase(user.getEmail())) {
            // Kiểm tra email mới đã tồn tại chưa
            userRepository.findByEmail(data.getEmail()).ifPresent(existingUser -> {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Email đã tồn tại trong hệ thống.");
            });

            // Gửi OTP và lưu email tạm thời
            otpService.sendOtpForEmailChange(data.getEmail());
            otpService.storePendingEmailUpdate(userId, data.getEmail());
            
            return new UpdateProfileResponseDTO(true, "OTP đã được gửi tới email mới.");
        }

        // Cập nhật các trường thông thường
        // Cảnh báo: Cho phép đổi roleId ở đây là một rủi ro bảo mật.
        userRepository.updateUserProfile(
                userId,
                data.getFullName(),
                data.getPhoneNumber(),
                data.getGender(),
                data.getRoleId() // Cảnh báo bảo mật!
        );

        return new UpdateProfileResponseDTO(false, "Thông tin đã được cập nhật.");
    }
    
    // Tương đương hàm verifyEmailOtp
    public String verifyEmailChangeOtp(Integer userId, String otp) {
        String newEmail = otpService.getPendingEmail(userId);
        if (newEmail == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Không có email đang chờ xác minh.");
        }
        
        // Kiểm tra OTP
        otpService.checkOtp(newEmail, otp);
        
        // Cập nhật email trong DB
        userRepository.updateUserEmail(userId, newEmail);
        
        // Xóa OTP và email tạm
        otpService.clearPendingUpdate(userId, newEmail);
        
        return "Email đã được cập nhật thành công.";
    }

    // Tương đương hàm updateUserImage
    public String updateUserImage(Integer userId, String newImageUrl) {
        UserModel user = getUserById(userId);
        String oldImageUrl = user.getImage();

        // Cập nhật DB trước
        userRepository.updateUserImage(userId, newImageUrl);

        // Xóa file ảnh cũ
        if (oldImageUrl != null && !oldImageUrl.isEmpty()) {
            fileStorageService.deleteFile(oldImageUrl);
        }

        return newImageUrl;
    }
}