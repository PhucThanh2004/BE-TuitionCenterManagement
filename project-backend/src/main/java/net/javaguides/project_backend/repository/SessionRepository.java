package net.javaguides.project_backend.repository;

import net.javaguides.project_backend.model.SessionModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessionRepository extends JpaRepository<SessionModel, Integer> {
    
    // Tương đương: where: { subjectId }, order: [['sessionDate', 'ASC']]
    List<SessionModel> findAllBySubject_IdOrderBySessionDateAsc(Long subjectId);
}