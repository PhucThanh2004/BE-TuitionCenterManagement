package net.javaguides.project_backend.repository;

import net.javaguides.project_backend.model.StudentSubjectModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentSubjectRepository extends JpaRepository<StudentSubjectModel, Integer> { // Giả sử ID là Integer

    // Tương đương: where: { subjectId }, include: [ { model: Student, ... } ]
    // Câu query này sẽ tải Student và UserInfo liên quan chỉ trong 1 lần gọi
    @Query("SELECT ss FROM StudentSubjectModel ss " +
           "JOIN FETCH ss.student s " +
           "LEFT JOIN FETCH s.userInfo u " + // Dùng LEFT JOIN phòng trường hợp userInfo là null
           "WHERE ss.subject.id = :subjectId")
    List<StudentSubjectModel> findAllBySubjectIdWithStudentAndUser(Long subjectId);
}