package net.javaguides.project_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.project_backend.model.TeacherSubjectModel;

@Repository
public interface TeacherSubjectRepository extends JpaRepository<TeacherSubjectModel, Long> {
    // Tự động có các hàm CRUD...
}