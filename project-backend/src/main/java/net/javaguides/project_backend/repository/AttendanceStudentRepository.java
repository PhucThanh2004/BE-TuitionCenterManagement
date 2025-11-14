package net.javaguides.project_backend.repository;

import net.javaguides.project_backend.model.AttendanceStudentModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AttendanceStudentRepository extends JpaRepository<AttendanceStudentModel, Integer> {

    // Dùng để tìm 1 bản ghi cụ thể
    Optional<AttendanceStudentModel> findBySession_IdAndStudent_Id(Integer sessionId, Long studentId);

    // *** TỐI ƯU HÓA (thay cho N+1 query) ***
    // Lấy TẤT CẢ bản ghi điểm danh của 1 list student TRONG 1 list session
    List<AttendanceStudentModel> findAllByStudent_IdInAndSession_IdIn(List<Long> studentIds, List<Integer> sessionIds);
}