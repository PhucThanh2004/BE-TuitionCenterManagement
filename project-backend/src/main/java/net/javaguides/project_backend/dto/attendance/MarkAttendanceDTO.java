package net.javaguides.project_backend.dto.attendance;

import lombok.Data;

@Data
public class MarkAttendanceDTO {
    private Integer sessionId;
    private Long studentId;
    private String status;
    private String note;
}