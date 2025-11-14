package net.javaguides.project_backend.dto.attendance;

import lombok.Data;
import net.javaguides.project_backend.model.StudentModel;

import java.util.List;

// Thông tin điểm danh của 1 sinh viên
@Data
public class StudentAttendanceDTO {
    private Long studentId;
    private String fullName;
    private List<AttendanceRecordDTO> attendances;

    public static StudentAttendanceDTO fromEntity(StudentModel entity, List<AttendanceRecordDTO> records) {
        StudentAttendanceDTO dto = new StudentAttendanceDTO();
        dto.setStudentId(entity.getId());
        // Xử lý trường hợp userInfo bị null
        if (entity.getUserInfo() != null) {
            dto.setFullName(entity.getUserInfo().getFullName());
        } else {
            dto.setFullName("Chưa có tên");
        }
        dto.setAttendances(records);
        return dto;
    }
}