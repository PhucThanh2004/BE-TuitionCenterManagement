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
@Table(name = "attendance_students")
public class AttendanceStudentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String status = "present"; // Xử lý defaultValue: 'present'

    @Column(columnDefinition = "TEXT")
    private String note;

    private Date created_at; // Từ timestamps: true
    private Date updated_at; // Từ timestamps: true

    // Quan hệ: AttendanceStudent.belongsTo(models.Session, { foreignKey: 'sessionId' });
    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false)
    private SessionModel session;

    // Quan hệ: AttendanceStudent.belongsTo(models.Student, { foreignKey: 'studentId' });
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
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