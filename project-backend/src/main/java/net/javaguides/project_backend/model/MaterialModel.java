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
@Table(name = "materials")
public class MaterialModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String fileURL; // Giữ nguyên tên 'fileURL' như trong Sequelize

    @Column(nullable = false)
    private String type; // video | document | slide | other

    @Column(nullable = false)
    private Date uploadedAt; // Từ định nghĩa: uploadedAt: { ... }

    // Từ 'timestamps: true', giống như UserModel
    private Date created_at;
    private Date updated_at;

    // Quan hệ: Material.belongsTo(models.Subject, { foreignKey: 'subjectId' });
    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private SubjectModel subject;

    // Quan hệ: Material.belongsTo(models.User, { foreignKey: 'uploadedBy' });
    // 'User' ở đây chính là 'UserModel' của bạn
    @ManyToOne
    @JoinColumn(name = "uploaded_by") // 'nullable = true' là mặc định
    private UserModel uploadedByUser; // Đổi tên trường để tránh trùng lặp với tên cột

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

    public String getFileURL() {
        return fileURL;
    }

    public void setFileURL(String fileURL) {
        this.fileURL = fileURL;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Date getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(Date uploadedAt) {
        this.uploadedAt = uploadedAt;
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

    public SubjectModel getSubject() {
        return subject;
    }

    public void setSubject(SubjectModel subject) {
        this.subject = subject;
    }

    public UserModel getUploadedByUser() {
        return uploadedByUser;
    }

    public void setUploadedByUser(UserModel uploadedByUser) {
        this.uploadedByUser = uploadedByUser;
    }
}