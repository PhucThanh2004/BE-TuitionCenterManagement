package net.javaguides.project_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.project_backend.model.TeacherAttendanceModel;

@Repository
public interface TeacherAttendanceRepository extends JpaRepository<TeacherAttendanceModel, Long> {
    // Tự động có các hàm CRUD...
}