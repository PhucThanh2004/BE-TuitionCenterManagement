package net.javaguides.project_backend.model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
@Table(name = "teachers")
public class TeacherModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // @Temporal(TemporalType.DATE) // Dùng java.util.Date cho DATEONLY
    private Date dateOfBirth;

    private String specialty;

    // Từ 'timestamps: true'
    private Date created_at;
    private Date updated_at;

    // --- CÁC QUAN HỆ ---

    // belongsTo(models.User, { foreignKey: 'userId', as: 'userInfo' });
    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserModel userInfo; // Tên trường khớp với 'as: userInfo'

    // belongsTo(models.Address, { foreignKey: 'addressId', as: 'addressInfo' });
    @ManyToOne
    @JoinColumn(name = "address_id")
    private AddressModel addressInfo; // Tên trường khớp với 'as: addressInfo'

    // hasMany(models.TeacherSubject, { foreignKey: 'teacherId' });
    @OneToMany(mappedBy = "teacher") // "teacher" là tên trường trong TeacherSubjectModel
    @JsonIgnore
    private List<TeacherSubjectModel> teacherSubjects;

    // hasMany(models.TeacherPayment, { foreignKey: 'teacherId' });
    @OneToMany(mappedBy = "teacher") // "teacher" là tên trường trong TeacherPaymentModel
    @JsonIgnore
    private List<TeacherPaymentModel> teacherPayments;

    // Getters and Setters
    // ... (Vui lòng tự thêm getters/setters cho đầy đủ các trường)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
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

    public UserModel getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(UserModel userInfo) {
        this.userInfo = userInfo;
    }

    public AddressModel getAddressInfo() {
        return addressInfo;
    }

    public void setAddressInfo(AddressModel addressInfo) {
        this.addressInfo = addressInfo;
    }

    public List<TeacherSubjectModel> getTeacherSubjects() {
        return teacherSubjects;
    }

    public void setTeacherSubjects(List<TeacherSubjectModel> teacherSubjects) {
        this.teacherSubjects = teacherSubjects;
    }

    public List<TeacherPaymentModel> getTeacherPayments() {
        return teacherPayments;
    }

    public void setTeacherPayments(List<TeacherPaymentModel> teacherPayments) {
        this.teacherPayments = teacherPayments;
    }
}