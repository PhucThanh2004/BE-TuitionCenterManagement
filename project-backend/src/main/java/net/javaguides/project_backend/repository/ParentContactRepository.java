package net.javaguides.project_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.project_backend.model.ParentContactModel;

@Repository
public interface ParentContactRepository extends JpaRepository<ParentContactModel, Long> {
    // Tự động có các hàm CRUD...
}