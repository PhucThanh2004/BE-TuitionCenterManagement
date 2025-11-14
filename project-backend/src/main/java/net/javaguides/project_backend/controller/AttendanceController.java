package net.javaguides.project_backend.controller;

import lombok.RequiredArgsConstructor;
import net.javaguides.project_backend.dto.attendance.AttendanceResponseDTO;
import net.javaguides.project_backend.dto.attendance.MarkAttendanceDTO;
import net.javaguides.project_backend.service.AttendanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    // Tương đương getAttendanceBySubject
    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<?> getAttendanceBySubject(@PathVariable Long subjectId) {
        try {
            AttendanceResponseDTO data = attendanceService.getAttendanceBySubject(subjectId);
            return ResponseEntity.ok(Map.of(
                "message", "Lấy danh sách học sinh và điểm danh thành công",
                "data", data
            ));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "message", "Lỗi server khi lấy điểm danh",
                "error", e.getMessage()
            ));
        }
    }

    // Tương đương markAttendanceStatus
    @PostMapping("/status")
    public ResponseEntity<?> markAttendanceStatus(@RequestBody MarkAttendanceDTO dto) {
        try {
            if (dto.getSessionId() == null || dto.getStudentId() == null) {
                return ResponseEntity.status(400).body(Map.of("message", "Thiếu sessionId hoặc studentId"));
            }
            Map<String, String> result = attendanceService.markAttendanceStatus(dto);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "message", "Lỗi server khi lưu trạng thái điểm danh",
                "error", e.getMessage()
            ));
        }
    }

    // Tương đương updateAttendanceNote
    @PostMapping("/note")
    public ResponseEntity<?> updateAttendanceNote(@RequestBody MarkAttendanceDTO dto) {
        try {
            if (dto.getSessionId() == null || dto.getStudentId() == null) {
                return ResponseEntity.status(400).body(Map.of("message", "Thiếu sessionId hoặc studentId"));
            }
            // Dùng chung MarkAttendanceDTO vì các trường giống nhau
            Map<String, String> result = attendanceService.updateAttendanceNote(dto);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "message", "Lỗi server khi lưu ghi chú",
                "error", e.getMessage()
            ));
        }
    }
}