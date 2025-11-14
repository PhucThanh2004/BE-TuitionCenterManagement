package net.javaguides.project_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.project_backend.model.SubjectScheduleModel;

@Repository
public interface SubjectScheduleRepository extends JpaRepository<SubjectScheduleModel, Long> {
    // Tự động có các hàm CRUD...
}