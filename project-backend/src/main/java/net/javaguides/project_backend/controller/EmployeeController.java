package net.javaguides.project_backend.controller;

import lombok.RequiredArgsConstructor;
import net.javaguides.project_backend.dto.DeleteMultipleDTO;
import net.javaguides.project_backend.dto.TeacherBasicDTO;
import net.javaguides.project_backend.dto.TeacherResponseDTO;
import net.javaguides.project_backend.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // Tương đương handleGetAllTeachers
    @GetMapping("/teachers")
    public ResponseEntity<Page<TeacherResponseDTO>> getAllTeachers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String specialty,
            @RequestParam(required = false) String gender
    ) {
        Pageable pageable = PageRequest.of(page, limit); // Chú ý: Spring Page bắt đầu từ 0
        Page<TeacherResponseDTO> response = employeeService.getAllTeachers(pageable, name, specialty, gender);
        return ResponseEntity.ok(response);
    }

    // Tương đương handleCreateNewEmployee
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createNewEmployee(
            @RequestParam Map<String, String> data,
            @RequestParam(value = "file", required = false) MultipartFile file
    ) {
        try {
            employeeService.createNewEmployee(data, file);
            return ResponseEntity.status(201).body(Map.of("errCode", 0, "message", "Thêm nhân viên mới thành công!"));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(Map.of("errCode", 1, "message", e.getMessage()));
        }
    }

    // Tương đương handleUpdateEmployee
    @PutMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateEmployee(
            @RequestParam Map<String, String> data,
            @RequestParam(value = "file", required = false) MultipartFile file
    ) {
        try {
            employeeService.updateEmployeeData(data, file);
            return ResponseEntity.ok(Map.of("errCode", 0, "message", "Cập nhật thông tin giáo viên thành công!"));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(Map.of("errCode", 1, "message", e.getMessage()));
        }
    }

    // Tương đương handleDeleteEmployee
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.ok(Map.of("errCode", 0, "message", "Xóa nhân viên thành công!"));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(Map.of("errCode", 1, "message", e.getMessage()));
        }
    }
    
    // Tương đương handleDeleteMultipleTeachers
    @PostMapping("/delete-multiple-teachers")
    public ResponseEntity<?> deleteMultipleTeachers(@RequestBody DeleteMultipleDTO dto) {
         try {
            employeeService.deleteMultipleTeachers(dto.getIds());
            return ResponseEntity.ok(Map.of("errCode", 0, "message", "Đã xóa " + dto.getIds().size() + " giáo viên thành công!"));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(Map.of("errCode", 1, "message", e.getMessage()));
        }
    }

    // Tương đương handleGetTeacherBasicList
    @GetMapping("/teachers/basic-list")
    public ResponseEntity<?> getTeacherBasicList() {
         try {
            List<TeacherBasicDTO> list = employeeService.getTeacherBasicList();
            return ResponseEntity.ok(Map.of("errCode", 0, "message", "OK", "data", list));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(Map.of("errCode", 1, "message", e.getMessage()));
        }
    }
    
    // Tương đương handleExportTeachersExcel
    @GetMapping("/export/teachers")
    public ResponseEntity<byte[]> exportTeachersToExcel(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String specialty,
            @RequestParam(required = false) String gender
    ) {
        try {
            byte[] buffer = employeeService.exportTeachersToExcel(name, specialty, gender);
            
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=danh-sach-giao-vien.xlsx");
            headers.add(HttpHeaders.CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(buffer);
                    
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}