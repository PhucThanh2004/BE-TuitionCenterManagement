package net.javaguides.project_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.project_backend.model.TeacherPaymentDetailModel;

@Repository
public interface TeacherPaymentDetailRepository extends JpaRepository<TeacherPaymentDetailModel, Long> {
    // Tự động có các hàm CRUD...
}