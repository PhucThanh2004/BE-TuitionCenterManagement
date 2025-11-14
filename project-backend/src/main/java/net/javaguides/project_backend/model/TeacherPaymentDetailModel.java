package net.javaguides.project_backend.model;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "teacher_payment_details") // Sequelize mặc định là 'TeacherPaymentDetails'
public class TeacherPaymentDetailModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Float totalHours;
    private Integer totalSessions;
    private Float salaryRate;
    private Float totalMoney;

    // Từ 'timestamps: true'
    private Date created_at;
    private Date updated_at;

    // --- CÁC QUAN HỆ ---

    // belongsTo(models.TeacherPayment, { foreignKey: 'paymentId' });
    @ManyToOne
    @JoinColumn(name = "payment_id")
    private TeacherPaymentModel teacherPayment;

    // belongsTo(models.Subject, { foreignKey: 'subjectId' });
    @ManyToOne
    @JoinColumn(name = "subject_id")
    private SubjectModel subject;

    // Getters and Setters
    // ... (Vui lòng tự thêm getters/setters cho đầy đủ các trường)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Float getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(Float totalHours) {
        this.totalHours = totalHours;
    }

    public Integer getTotalSessions() {
        return totalSessions;
    }

    public void setTotalSessions(Integer totalSessions) {
        this.totalSessions = totalSessions;
    }

    public Float getSalaryRate() {
        return salaryRate;
    }

    public void setSalaryRate(Float salaryRate) {
        this.salaryRate = salaryRate;
    }

    public Float getTotalMoney() {
        return totalMoney;
    }

    public void setTotalMoney(Float totalMoney) {
        this.totalMoney = totalMoney;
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

    public TeacherPaymentModel getTeacherPayment() {
        return teacherPayment;
    }

    public void setTeacherPayment(TeacherPaymentModel teacherPayment) {
        this.teacherPayment = teacherPayment;
    }

    public SubjectModel getSubject() {
        return subject;
    }

    public void setSubject(SubjectModel subject) {
        this.subject = subject;
    }
}