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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
// import jakarta.persistence.Temporal;
// import jakarta.persistence.TemporalType;

@Entity
@Table(name = "teacher_payments") // Sequelize mặc định là 'TeacherPayments'
public class TeacherPaymentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(precision = 10, scale = 2) // Giống DECIMAL(10, 2)
    private BigDecimal amount;

    // @Temporal(TemporalType.DATE) // Dùng java.util.Date cho DATEONLY
    private Date paymentDate;

    private String status;

    @Column(columnDefinition = "TEXT")
    private String notes;

    // Từ 'timestamps: true'
    private Date created_at;
    private Date updated_at;

    // --- CÁC QUAN HỆ ---

    // belongsTo(models.Teacher, { foreignKey: 'teacherId' });
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private TeacherModel teacher;

    // hasMany(models.TeacherPaymentDetail, { foreignKey: "paymentId" });
    @OneToMany(mappedBy = "teacherPayment") // "teacherPayment" là tên trường trong TeacherPaymentDetailModel
    @JsonIgnore
    private List<TeacherPaymentDetailModel> teacherPaymentDetails;

    // Getters and Setters
    // ... (Vui lòng tự thêm getters/setters cho đầy đủ các trường)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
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

    public TeacherModel getTeacher() {
        return teacher;
    }

    public void setTeacher(TeacherModel teacher) {
        this.teacher = teacher;
    }

    public List<TeacherPaymentDetailModel> getTeacherPaymentDetails() {
        return teacherPaymentDetails;
    }

    public void setTeacherPaymentDetails(List<TeacherPaymentDetailModel> teacherPaymentDetails) {
        this.teacherPaymentDetails = teacherPaymentDetails;
    }
}