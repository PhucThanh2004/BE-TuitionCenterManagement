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
@Table(name = "feedbacks")
public class FeedbackModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false)
    private Integer rating; // 1-5

    @Column(nullable = false)
    private Date createdAt; // Từ định nghĩa: createdAt: { ... defaultValue: DataTypes.NOW }
    
    // Không có updated_at vì 'updatedAt: false' trong Sequelize

    // Quan hệ: Feedback.belongsTo(models.Session, { foreignKey: 'sessionId' });
    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false)
    private SessionModel session;

    // Quan hệ: Feedback.belongsTo(models.Student, { foreignKey: 'studentId' });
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public SessionModel getSession() {
        return session;
    }

    public void setSession(SessionModel session) {
        this.session = session;
    }

    public StudentModel getStudent() {
        return student;
    }

    public void setStudent(StudentModel student) {
        this.student = student;
    }
}