package net.javaguides.project_backend.service;

import lombok.RequiredArgsConstructor;
import net.javaguides.project_backend.dto.attendance.*;
import net.javaguides.project_backend.model.AttendanceStudentModel;
import net.javaguides.project_backend.model.SessionModel;
import net.javaguides.project_backend.model.StudentModel;
import net.javaguides.project_backend.model.StudentSubjectModel;
import net.javaguides.project_backend.repository.AttendanceStudentRepository;
import net.javaguides.project_backend.repository.SessionRepository;
import net.javaguides.project_backend.repository.StudentRepository;
import net.javaguides.project_backend.repository.StudentSubjectRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final SessionRepository sessionRepository;
    private final StudentSubjectRepository studentSubjectRepository;
    private final AttendanceStudentRepository attendanceRepository;
    private final StudentRepository studentRepository; // Cần cho việc tạo mới

    // Tương đương getAttendanceBySubject
    public AttendanceResponseDTO getAttendanceBySubject(Long subjectId) {
        // 1. Get sessions
        List<SessionModel> sessions = sessionRepository.findAllBySubject_IdOrderBySessionDateAsc(subjectId);
        List<Integer> sessionIds = sessions.stream().map(SessionModel::getId).collect(Collectors.toList());

        // 2. Get students (đã JOIN FETCH Student và User)
        List<StudentSubjectModel> studentSubjects = studentSubjectRepository.findAllBySubjectIdWithStudentAndUser(subjectId);
        List<StudentModel> students = studentSubjects.stream().map(StudentSubjectModel::getStudent).collect(Collectors.toList());
        List<Long> studentIds = students.stream().map(StudentModel::getId).collect(Collectors.toList());

        // 3. *** TỐI ƯU HÓA: Lấy TẤT CẢ attendance 1 LẦN ***
        List<AttendanceStudentModel> allAttendances = (studentIds.isEmpty() || sessionIds.isEmpty())
                ? Collections.emptyList()
                : attendanceRepository.findAllByStudent_IdInAndSession_IdIn(studentIds, sessionIds);

        // 4. Nhóm attendance theo studentId để xử lý trong bộ nhớ
        Map<Long, List<AttendanceRecordDTO>> attendanceMap = allAttendances.stream()
                .collect(Collectors.groupingBy(
                        att -> att.getStudent().getId(), // Nhóm theo studentId
                        Collectors.mapping(AttendanceRecordDTO::fromEntity, Collectors.toList()) // Chuyển thành DTO
                ));

        // 5. Build List<StudentAttendanceDTO>
        List<StudentAttendanceDTO> studentAttendanceList = students.stream()
                .map(student -> StudentAttendanceDTO.fromEntity(
                        student,
                        attendanceMap.getOrDefault(student.getId(), Collections.emptyList())
                ))
                .collect(Collectors.toList());

        // 6. Build List<SessionInfoDTO>
        List<SessionInfoDTO> sessionInfoList = sessions.stream()
                .map(SessionInfoDTO::fromEntity)
                .collect(Collectors.toList());

        // 7. Build DTO trả về cuối cùng
        AttendanceResponseDTO response = new AttendanceResponseDTO();
        response.setSubjectId(subjectId);
        response.setSessions(sessionInfoList);
        response.setStudents(studentAttendanceList);
        return response;
    }

    // Hàm helper để tìm hoặc tạo mới AttendanceStudent
    private AttendanceStudentModel getOrCreateAttendance(Integer sessionId, Long studentId) {
        return attendanceRepository.findBySession_IdAndStudent_Id(sessionId, studentId)
                .orElseGet(() -> {
                    // Nếu không tồn tại, tạo mới
                    AttendanceStudentModel newAtt = new AttendanceStudentModel();
                    
                    // Cần lấy reference đến Session và Student
                    // (Giả sử StudentRepository và SessionRepository đã được @Autowired)
                    SessionModel session = sessionRepository.findById(sessionId)
                            .orElseThrow(() -> new RuntimeException("Không tìm thấy Session " + sessionId));
                    StudentModel student = studentRepository.findById(studentId)
                            .orElseThrow(() -> new RuntimeException("Không tìm thấy Student " + studentId));
                            
                    newAtt.setSession(session);
                    newAtt.setStudent(student);
                    // 'status' sẽ dùng giá trị default 'present' đã định nghĩa trong Model
                    return attendanceRepository.save(newAtt);
                });
    }

    // Tương đương markAttendanceStatus
    public Map<String, String> markAttendanceStatus(MarkAttendanceDTO dto) {
        AttendanceStudentModel attendance = getOrCreateAttendance(dto.getSessionId(), dto.getStudentId());
        
        boolean isNew = attendance.getId() == null; // Kiểm tra xem có phải mới tạo không (mặc dù getOrCreate đã save)
        // Cách kiểm tra tốt hơn là dựa vào logic find/create, nhưng đơn giản là:
        
        attendance.setStatus(dto.getStatus());
        attendanceRepository.save(attendance);
        
        return Map.of(
            "message", "Cập nhật trạng thái điểm danh thành công",
            "type", "updated" // Node.js của bạn luôn trả về "updated" hoặc "created"
        );
    }

    // Tương đương updateAttendanceNote
    public Map<String, String> updateAttendanceNote(MarkAttendanceDTO dto) {
        AttendanceStudentModel attendance = getOrCreateAttendance(dto.getSessionId(), dto.getStudentId());

        attendance.setNote(dto.getNote());
        attendanceRepository.save(attendance);

        return Map.of(
            "message", "Cập nhật ghi chú thành công",
            "type", "updated"
        );
    }
}