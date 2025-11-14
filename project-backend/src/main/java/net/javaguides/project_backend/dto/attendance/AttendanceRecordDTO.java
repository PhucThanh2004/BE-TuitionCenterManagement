package net.javaguides.project_backend.dto.attendance;

import lombok.Data;
import net.javaguides.project_backend.model.AttendanceStudentModel;

// Thông tin điểm danh rút gọn
@Data
public class AttendanceRecordDTO {
    private Integer sessionId;
    private String status;
    private String note;

    public static AttendanceRecordDTO fromEntity(AttendanceStudentModel entity) {
        AttendanceRecordDTO dto = new AttendanceRecordDTO();
        dto.setSessionId(entity.getSession().getId());
        dto.setStatus(entity.getStatus());
        dto.setNote(entity.getNote());
        return dto;
    }
}