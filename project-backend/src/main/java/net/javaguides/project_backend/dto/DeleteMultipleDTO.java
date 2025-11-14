package net.javaguides.project_backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class DeleteMultipleDTO {
    private List<Long> ids; // Danh sách các userId
}