package net.javaguides.project_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.project_backend.model.StudentAssignmentModel;

@Repository
public interface StudentAssignmentRepository extends JpaRepository<StudentAssignmentModel, Long> {
    // Tự động có các hàm CRUD...
}