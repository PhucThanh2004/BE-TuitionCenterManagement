package net.javaguides.project_backend.repository;

import net.javaguides.project_backend.model.AssignmentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<AssignmentModel, Integer> {

    // Tương đương với:
    // include: [ { model: db.Session, where: { subjectId } } ]
    // order: [['dueDate', 'ASC']]
    @Query("SELECT a FROM AssignmentModel a JOIN a.session s WHERE s.subject.id = :subjectId ORDER BY a.dueDate ASC")
    List<AssignmentModel> findBySubjectIdWithSession(@Param("subjectId") Long subjectId);
}