package net.javaguides.project_backend.repository;

import net.javaguides.project_backend.model.AddressModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<AddressModel, Integer> {
}