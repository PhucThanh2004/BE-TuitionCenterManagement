package net.javaguides.project_backend.dto;

import lombok.Data;
import net.javaguides.project_backend.model.TeacherModel;

@Data
public class TeacherBasicDTO {
    private Integer id; // ID của bảng Teacher
    private Long userId; // ID của bảng User
    private String fullName;
    private String email;
    private String phoneNumber;
    private Boolean gender;
    private String specialty;

    public static TeacherBasicDTO fromEntity(TeacherModel teacher) {
        TeacherBasicDTO dto = new TeacherBasicDTO();
        dto.setId(teacher.getId());
        dto.setUserId(teacher.getUserInfo().getId());
        dto.setFullName(teacher.getUserInfo().getFullName());
        dto.setEmail(teacher.getUserInfo().getEmail());
        dto.setPhoneNumber(teacher.getUserInfo().getPhoneNumber());
        dto.setGender(teacher.getUserInfo().getGender());
        dto.setSpecialty(teacher.getSpecialty());
        return dto;
    }
}