package net.javaguides.project_backend.dto.attendance;

import lombok.Data;
import java.util.List;

// DTO trả về cuối cùng
@Data
public class AttendanceResponseDTO {
    private Long subjectId;
    private List<SessionInfoDTO> sessions;
    private List<StudentAttendanceDTO> students;
}