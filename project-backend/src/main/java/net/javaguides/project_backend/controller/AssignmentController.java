package net.javaguides.project_backend.controller;

import lombok.RequiredArgsConstructor;
import net.javaguides.project_backend.dto.AssignmentResponseDTO;
import net.javaguides.project_backend.model.AssignmentModel;
import net.javaguides.project_backend.service.AssignmentService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/assignments") // Đặt một tiền tố chung
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    // Tương đương uploadAssignment (POST /)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createAssignment(
            @RequestParam("sessionId") Long sessionId,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("dueDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Date dueDate,
            @RequestParam(value = "file", required = false) MultipartFile file
    ) {
        try {
            AssignmentModel assignment = assignmentService.createAssignment(sessionId, title, description, dueDate, file);
            return ResponseEntity.ok(Map.of("message", "Tạo assignment thành công", "data", assignment));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("message", e.getMessage()));
        }
    }

    // Tương đương updateAssignment (PUT /:assignmentId)
    @PutMapping(value = "/{assignmentId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateAssignment(
            @PathVariable Integer assignmentId,
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "dueDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Date dueDate,
            @RequestParam(value = "file", required = false) MultipartFile file
    ) {
        try {
            AssignmentModel updated = assignmentService.updateAssignment(assignmentId, title, description, dueDate, file);
            return ResponseEntity.ok(Map.of("message", "Cập nhật assignment thành công", "data", updated));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("message", e.getMessage()));
        }
    }

    // Tương đương deleteAssignment (DELETE /:assignmentId)
    @DeleteMapping("/{assignmentId}")
    public ResponseEntity<?> deleteAssignment(@PathVariable Integer assignmentId) {
        try {
            assignmentService.deleteAssignment(assignmentId);
            return ResponseEntity.ok(Map.of("message", "Xóa assignment thành công"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("message", e.getMessage()));
        }
    }

    // Tương đương getAssignmentsBySubject (GET /subject/:subjectId)
    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<?> getAssignmentsBySubject(@PathVariable Long subjectId) {
        try {
            List<AssignmentResponseDTO> assignments = assignmentService.getAssignmentsBySubject(subjectId);
            return ResponseEntity.ok(Map.of(
                "message", "Lấy danh sách assignment theo môn thành công",
                "data", assignments
            ));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("message", e.getMessage()));
        }
    }
}