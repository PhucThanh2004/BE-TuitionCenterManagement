package net.javaguides.project_backend.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "subjects")
public class SubjectModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String grade;

    @Column(precision = 10, scale = 2) // Giống DECIMAL(10, 2)
    private BigDecimal price;

    private String status = "active"; // Xử lý defaultValue

    @Column(nullable = false)
    private Integer maxStudents = 30; // Xử lý defaultValue và allowNull

    @Column(nullable = false)
    private Integer sessionsPerWeek = 1; // Xử lý defaultValue và allowNull

    private String image;

    @Column(columnDefinition = "TEXT")
    private String note;

    // Từ 'timestamps: true'
    private Date created_at;
    private Date updated_at;

    // --- CÁC QUAN HỆ ---

    // hasMany(models.StudentSubject, { foreignKey: 'subjectId' });
    @OneToMany(mappedBy = "subject") // "subject" là tên trường trong StudentSubjectModel
    @JsonIgnore
    private List<StudentSubjectModel> studentSubjects;

    // hasMany(models.TeacherSubject, { foreignKey: 'subjectId' });
    @OneToMany(mappedBy = "subject") // "subject" là tên trường trong TeacherSubjectModel
    @JsonIgnore
    private List<TeacherSubjectModel> teacherSubjects;

    // Getters and Setters
    // ... (Vui lòng tự thêm getters/setters cho đầy đủ các trường)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getMaxStudents() {
        return maxStudents;
    }

    public void setMaxStudents(Integer maxStudents) {
        this.maxStudents = maxStudents;
    }

    public Integer getSessionsPerWeek() {
        return sessionsPerWeek;
    }

    public void setSessionsPerWeek(Integer sessionsPerWeek) {
        this.sessionsPerWeek = sessionsPerWeek;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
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

    public List<StudentSubjectModel> getStudentSubjects() {
        return studentSubjects;
    }

    public void setStudentSubjects(List<StudentSubjectModel> studentSubjects) {
        this.studentSubjects = studentSubjects;
    }

    public List<TeacherSubjectModel> getTeacherSubjects() {
        return teacherSubjects;
    }

    public void setTeacherSubjects(List<TeacherSubjectModel> teacherSubjects) {
        this.teacherSubjects = teacherSubjects;
    }
}