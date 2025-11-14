package net.javaguides.project_backend.model;
import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_assignments")
public class StudentAssignmentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String submittedStatus = "pending"; // Xử lý defaultValue

    @Column(columnDefinition = "TEXT")
    private String feedback;

    // Từ 'timestamps: true'
    private Date created_at;
    private Date updated_at;

    // --- CÁC QUAN HỆ ---

    // belongsTo(models.Assignment, { foreignKey: 'assignmentId' });
    @ManyToOne
    @JoinColumn(name = "assignment_id", nullable = false)
    private AssignmentModel assignment;

    // belongsTo(models.Student, { foreignKey: 'studentId' });
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private StudentModel student;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSubmittedStatus() {
        return submittedStatus;
    }

    public void setSubmittedStatus(String submittedStatus) {
        this.submittedStatus = submittedStatus;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public Date getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }

    public AssignmentModel getAssignment() {
        return assignment;
    }

    public void setAssignment(AssignmentModel assignment) {
        this.assignment = assignment;
    }

    public StudentModel getStudent() {
        return student;
    }

    public void setStudent(StudentModel student) {
        this.student = student;
    }
}