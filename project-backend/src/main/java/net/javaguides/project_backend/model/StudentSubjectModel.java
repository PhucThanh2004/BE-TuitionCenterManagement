package net.javaguides.project_backend.model;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
// import jakarta.persistence.Temporal;
// import jakarta.persistence.TemporalType;

@Entity
@Table(name = "studentsubjects")
public class StudentSubjectModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; // Sequelize tự động thêm 'id'

    // @Temporal(TemporalType.DATE) // Dùng java.util.Date cho DATEONLY
    private Date enrollmentDate;

    // Từ 'timestamps: true'
    private Date created_at;
    private Date updated_at;

    // --- CÁC QUAN HỆ ---

    // belongsTo(models.Student, { foreignKey: 'studentId' });
    @ManyToOne
    @JoinColumn(name = "student_id")
    private StudentModel student;

    // belongsTo(models.Subject, { foreignKey: 'subjectId' });
    @ManyToOne
    @JoinColumn(name = "subject_id")
    private SubjectModel subject;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(Date enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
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

    public StudentModel getStudent() {
        return student;
    }

    public void setStudent(StudentModel student) {
        this.student = student;
    }

    public SubjectModel getSubject() {
        return subject;
    }

    public void setSubject(SubjectModel subject) {
        this.subject = subject;
    }
}