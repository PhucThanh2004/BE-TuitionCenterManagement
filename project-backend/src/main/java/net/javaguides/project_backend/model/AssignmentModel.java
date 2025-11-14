package net.javaguides.project_backend.model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "assignments")
public class AssignmentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Date dueDate;

    private String file;

    private Date created_at; // Từ timestamps: true
    private Date updated_at; // Từ timestamps: true

    // Quan hệ: Assignment.belongsTo(models.Session, { foreignKey: 'sessionId' });
    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false) // 'sessionId' -> 'session_id'
    private SessionModel session;

    // Quan hệ: Assignment.hasMany(models.StudentAssignment, { foreignKey: 'assignmentId' });
    @OneToMany(mappedBy = "assignment") // "assignment" là tên trường trong StudentAssignmentModel
    @JsonIgnore
    private List<StudentAssignmentModel> studentAssignments;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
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

    public List<StudentAssignmentModel> getStudentAssignments() {
        return studentAssignments;
    }

    public void setStudentAssignments(List<StudentAssignmentModel> studentAssignments) {
        this.studentAssignments = studentAssignments;
    }
}