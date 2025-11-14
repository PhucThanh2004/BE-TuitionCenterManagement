package net.javaguides.project_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.project_backend.model.RoomModel;

@Repository
public interface RoomRepository extends JpaRepository<RoomModel, Long> {
    // Tự động có các hàm CRUD...
}