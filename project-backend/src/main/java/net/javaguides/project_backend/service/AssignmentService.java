package net.javaguides.project_backend.service;

import lombok.RequiredArgsConstructor;
import net.javaguides.project_backend.dto.AssignmentResponseDTO;
import net.javaguides.project_backend.model.AssignmentModel;
import net.javaguides.project_backend.model.SessionModel;
import net.javaguides.project_backend.repository.AssignmentRepository;
import net.javaguides.project_backend.repository.SessionRepository; // Giả sử bạn có cái này
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Tự động @Autowired
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final SessionRepository sessionRepository; // Dùng để tìm session
    private final FileStorageService fileStorageService;

    // Đường dẫn lưu file assignment
    private static final String ASSIGNMENT_UPLOAD_PATH = "uploads/assignments";

    // Tương đương createAssignment
    public AssignmentModel createAssignment(Long sessionId, String title, String description, Date dueDate, MultipartFile file) {
        
        SessionModel session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy session với ID: " + sessionId));

        String fileUrl = null;
        if (file != null && !file.isEmpty()) {
            fileUrl = fileStorageService.saveFile(file, ASSIGNMENT_UPLOAD_PATH);
        }

        AssignmentModel assignment = new AssignmentModel();
        assignment.setSession(session);
        assignment.setTitle(title);
        assignment.setDescription(description);
        assignment.setDueDate(dueDate);
        assignment.setFile(fileUrl);
        // created_at, updated_at sẽ tự động nếu bạn dùng @EnableJpaAuditing

        return assignmentRepository.save(assignment);
    }

    // Tương đương updateAssignment
    public AssignmentModel updateAssignment(Integer assignmentId, String title, String description, Date dueDate, MultipartFile file) {
        
        AssignmentModel assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy assignment với ID: " + assignmentId));

        // Cập nhật các trường dữ liệu
        if (title != null) assignment.setTitle(title);
        if (description != null) assignment.setDescription(description);
        if (dueDate != null) assignment.setDueDate(dueDate);

        // Xử lý file
        if (file != null && !file.isEmpty()) {
            // Xóa file cũ nếu có
            if (assignment.getFile() != null) {
                fileStorageService.deleteFile(assignment.getFile());
            }
            // Lưu file mới
            String newFileUrl = fileStorageService.saveFile(file, ASSIGNMENT_UPLOAD_PATH);
            assignment.setFile(newFileUrl);
        }

        return assignmentRepository.save(assignment);
    }

    // Tương đương deleteAssignment
    public void deleteAssignment(Integer assignmentId) {
        AssignmentModel assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy assignment với ID: " + assignmentId));

        // Xóa file đính kèm nếu có
        if (assignment.getFile() != null) {
            fileStorageService.deleteFile(assignment.getFile());
        }

        assignmentRepository.delete(assignment);
    }

    // Tương đương getAssignmentsBySubject
    public List<AssignmentResponseDTO> getAssignmentsBySubject(Long subjectId) {
        List<AssignmentModel> assignments = assignmentRepository.findBySubjectIdWithSession(subjectId);

        // Chuyển đổi sang DTO
        return assignments.stream()
                .map(assignment -> {
                    // Lấy kích thước file (giống logic fs.statSync của bạn)
                    String fileSize = fileStorageService.getFileSize(assignment.getFile());
                    return AssignmentResponseDTO.fromEntity(assignment, fileSize);
                })
                .collect(Collectors.toList());
    }
}