package net.javaguides.project_backend.dto;

import lombok.Data;
import net.javaguides.project_backend.model.AssignmentModel;
import net.javaguides.project_backend.model.SessionModel;

import java.util.Date;

@Data // Tự động tạo Getters, Setters, toString... (cần dependency Lombok)
public class AssignmentResponseDTO {
    private Integer id;
    private String title;
    private String description;
    private Date dueDate;
    private String file;
    private String fileSize; // Thêm trường fileSize
    private SessionModel session; // Giữ thông tin session

    // Hàm chuyển đổi từ Entity -> DTO
    public static AssignmentResponseDTO fromEntity(AssignmentModel entity, String fileSize) {
        AssignmentResponseDTO dto = new AssignmentResponseDTO();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setDescription(entity.getDescription());
        dto.setDueDate(entity.getDueDate());
        dto.setFile(entity.getFile());
        dto.setSession(entity.getSession());
        dto.setFileSize(fileSize); // Gán fileSize
        return dto;
    }
}