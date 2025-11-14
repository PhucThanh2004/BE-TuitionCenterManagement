package net.javaguides.project_backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {

    // Lấy đường dẫn gốc từ application.properties (ví dụ: "public")
    @Value("${file.upload-root}")
    private String uploadRoot;

    /**
     * @param file    Đối tượng file
     * @param subPath Đường dẫn con (ví dụ: "uploads/assignments")
     * @return URL tương đối (ví dụ: /uploads/assignments/ten_file.pdf)
     */
    public String saveFile(MultipartFile file, String subPath) {
        try {
            // Path thư mục vật lý (ví dụ: public/uploads/assignments)
            Path uploadPath = Paths.get(uploadRoot).resolve(subPath);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Tạo tên file duy nhất
            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);

            // Lưu file
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Trả về URL path (ví dụ: /uploads/assignments/fileName.pdf)
            return "/" + subPath + "/" + fileName;

        } catch (IOException e) {
            throw new RuntimeException("Không thể lưu file: " + e.getMessage());
        }
    }

    /**
     * @param fileUrlPath URL tương đối của file (ví dụ: /uploads/assignments/ten_file.pdf)
     */
    public void deleteFile(String fileUrlPath) {
        if (fileUrlPath == null || fileUrlPath.isEmpty()) {
            return;
        }
        try {
            // Chuyển đổi URL path -> File system path
            // (ví dụ: /uploads/assignments/file.pdf -> public/uploads/assignments/file.pdf)
            String filePath = uploadRoot + fileUrlPath;
            File file = new File(filePath);

            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi xóa file cũ: " + e.getMessage());
        }
    }

    /**
     * Lấy kích thước file
     * @param fileUrlPath URL tương đối của file
     * @return String biểu thị kích thước (ví dụ: "1.23 MB")
     */
    public String getFileSize(String fileUrlPath) {
        if (fileUrlPath == null || fileUrlPath.isEmpty()) {
            return "N/A";
        }
        try {
            String filePath = uploadRoot + fileUrlPath;
            File file = new File(filePath);
            if (file.exists()) {
                long bytes = file.length();
                return String.format("%.2f MB", (double) bytes / (1024 * 1024));
            }
            return "Không tìm thấy";
        } catch (Exception e) {
            return "Không xác định";
        }
    }
}