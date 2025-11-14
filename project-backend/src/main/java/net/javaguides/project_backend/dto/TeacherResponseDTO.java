package net.javaguides.project_backend.dto;

import lombok.Data;
import net.javaguides.project_backend.model.TeacherModel;

import java.util.Date;
import java.util.Map;

@Data
public class TeacherResponseDTO {
    private Long id; // Lấy từ UserModel
    private String email;
    private String fullName;
    private String phoneNumber;
    private Boolean gender;
    private String image;
    private String roleId;
    private String roleName;
    private Date dateOfBirth;
    private String specialty;
    private AddressDTO address;

    // Map định nghĩa Role (giống roleMapping)
    private static final Map<String, String> roleMapping = Map.of(
        "R0", "Admin",
        "R1", "Giáo viên",
        "R2", "Học sinh"
    );

    public static TeacherResponseDTO fromEntity(TeacherModel teacher) {
        TeacherResponseDTO dto = new TeacherResponseDTO();
        
        dto.setId(teacher.getUserInfo().getId());
        dto.setEmail(teacher.getUserInfo().getEmail());
        dto.setFullName(teacher.getUserInfo().getFullName());
        dto.setPhoneNumber(teacher.getUserInfo().getPhoneNumber());
        dto.setGender(teacher.getUserInfo().getGender());
        dto.setImage(teacher.getUserInfo().getImage());
        dto.setRoleId(teacher.getUserInfo().getRoleId());
        dto.setRoleName(roleMapping.getOrDefault(teacher.getUserInfo().getRoleId(), ""));
        
        dto.setDateOfBirth(teacher.getDateOfBirth());
        dto.setSpecialty(teacher.getSpecialty());
        dto.setAddress(AddressDTO.fromEntity(teacher.getAddressInfo()));

        return dto;
    }
}