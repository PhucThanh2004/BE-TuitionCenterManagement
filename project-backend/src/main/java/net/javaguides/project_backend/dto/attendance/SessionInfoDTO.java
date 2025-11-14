package net.javaguides.project_backend.dto.attendance;

import lombok.Data;
import net.javaguides.project_backend.model.SessionModel;

import java.util.Date;

// Thông tin session rút gọn
@Data
public class SessionInfoDTO {
    private Integer sessionId;
    private Date date;
    private Date startTime;
    private Date endTime;

    public static SessionInfoDTO fromEntity(SessionModel entity) {
        SessionInfoDTO dto = new SessionInfoDTO();
        dto.setSessionId(entity.getId());
        dto.setDate(entity.getSessionDate());
        dto.setStartTime(entity.getStartTime());
        dto.setEndTime(entity.getEndTime());
        return dto;
    }
}