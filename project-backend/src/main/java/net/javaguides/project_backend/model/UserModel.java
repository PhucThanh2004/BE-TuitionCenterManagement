package net.javaguides.project_backend.model;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "users") // Giữ 'users' giống như file mẫu ban đầu
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; // Sequelize tự động thêm 'id', 'user_id' là tên cũ

    private String email;
    private String password;
    private String fullName;
    private String phoneNumber;
    private Boolean gender; // Đã đổi thành Boolean
    private String image;
    private String roleId;

    // Từ 'timestamps: true', giữ nguyên phong cách của file mẫu
    private Date created_at;
    private Date updated_at; // Đã bỏ @Transient

    // --- CÁC QUAN HỆ ---

    // hasOne(models.Teacher, { foreignKey: 'userId', as: 'teacherInfo' });
    @OneToOne(mappedBy = "userInfo") // "userInfo" là tên trường trong TeacherModel
    @JsonIgnore
    private TeacherModel teacherInfo;
    
    // hasOne(models.Student, { foreignKey: 'userId', as: 'studentInfo' });
    @OneToOne(mappedBy = "userInfo") // "userInfo" là tên trường trong StudentModel
    @JsonIgnore
    private StudentModel studentInfo;
    
    // Getters and Setters
    // ... (Vui lòng tự thêm getters/setters cho đầy đủ các trường)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Boolean getGender() {
        return gender;
    }

    public void setGender(Boolean gender) {
        this.gender = gender;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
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

    public TeacherModel getTeacherInfo() {
        return teacherInfo;
    }

    public void setTeacherInfo(TeacherModel teacherInfo) {
        this.teacherInfo = teacherInfo;
    }

    public StudentModel getStudentInfo() {
        return studentInfo;
    }

    public void setStudentInfo(StudentModel studentInfo) {
        this.studentInfo = studentInfo;
    }
}