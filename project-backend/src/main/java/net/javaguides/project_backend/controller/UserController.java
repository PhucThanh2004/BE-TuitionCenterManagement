package net.javaguides.project_backend.controller;

import net.javaguides.project_backend.dto.OtpRequestDTO;
import net.javaguides.project_backend.dto.UpdateProfileResponseDTO;
import net.javaguides.project_backend.model.UserModel;
import net.javaguides.project_backend.service.FileStorageService;
import net.javaguides.project_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/users") // Đặt base path cho user
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private FileStorageService fileStorageService;

    // Tương đương: const getUser
    // Giả định userId được lấy từ param.
    // Trong thực tế, bạn nên dùng Spring Security và @AuthenticationPrincipal
    @GetMapping("/profile")
    public ResponseEntity<UserModel> getUser(@RequestParam("userId") Integer userId) {
        // Chỗ này (req.user.id) trong code Express là lấy từ token (đã auth)
        // Tạm thời dùng RequestParam để test
        UserModel user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    // Tương đương: const updateProfile
    @PutMapping("/profile")
    public ResponseEntity<UpdateProfileResponseDTO> updateProfile(
            @RequestParam("userId") Integer userId,
            @RequestBody UserModel profileData) {
        
        UpdateProfileResponseDTO response = userService.updateUserProfile(userId, profileData);
        return ResponseEntity.ok(response);
    }

    // Tương đương: const verifyEmailChangeOtp
    @PostMapping("/profile/verify-email")
    public ResponseEntity<Map<String, String>> verifyEmailChangeOtp(
            @RequestParam("userId") Integer userId,
            @RequestBody OtpRequestDTO otpRequest) {
        
        String message = userService.verifyEmailChangeOtp(userId, otpRequest.getOtp());
        return ResponseEntity.ok(Map.of("message", message));
    }

    // Tương đương: const updateImageProfile
    @PutMapping("/profile/image")
    public ResponseEntity<Map<String, String>> updateImageProfile(
            @RequestParam("userId") Integer userId,
            @RequestParam("image") MultipartFile file) {

        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vui lòng chọn ảnh để tải lên.");
        }

        // 1. Lưu file và lấy URL (thay thế logic Multer + req.file.filename)
        String imageUrl = fileStorageService.saveFile(file);

        // 2. Cập nhật DB và xóa file cũ
        String updatedImageUrl = userService.updateUserImage(userId, imageUrl);

        return ResponseEntity.ok(Map.of(
                "message", "Ảnh đại diện đã được cập nhật.",
                "image", updatedImageUrl
        ));
    }
}