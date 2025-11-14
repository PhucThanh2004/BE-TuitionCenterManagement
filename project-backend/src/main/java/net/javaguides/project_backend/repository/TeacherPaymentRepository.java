package net.javaguides.project_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.project_backend.model.TeacherPaymentModel;

@Repository
public interface TeacherPaymentRepository extends JpaRepository<TeacherPaymentModel, Long> {
    // Tự động có các hàm CRUD...
}