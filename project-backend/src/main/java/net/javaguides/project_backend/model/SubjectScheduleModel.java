package net.javaguides.project_backend.model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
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
@Table(name = "subject_schedules")
public class SubjectScheduleModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Integer dayOfWeek; // 0=CN, 1=T2, ...

    // @Temporal(TemporalType.TIME)
    @Column(nullable = false)
    private Date startTime;

    // @Temporal(TemporalType.TIME)
    @Column(nullable = false)
    private Date endTime;

    // @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date startDate;

    // @Temporal(TemporalType.DATE)
    private Date endDate; // allowNull: true là mặc định

    // Từ 'timestamps: true'
    private Date created_at;
    private Date updated_at;

    // --- CÁC QUAN HỆ ---

    // belongsTo(models.Subject, { foreignKey: 'subjectId' });
    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private SubjectModel subject;

    // belongsTo(models.Room, { foreignKey: 'roomId' });
    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private RoomModel room;

    // hasMany(models.Session, { foreignKey: 'scheduleId', onDelete: 'CASCADE' });
    @OneToMany(
        mappedBy = "subjectSchedule", // Tên trường trong SessionModel
        cascade = CascadeType.REMOVE, // Tương đương onDelete: 'CASCADE'
        orphanRemoval = true
    )
    @JsonIgnore
    private List<SessionModel> sessions;

    // Getters and Setters
    // ... (Vui lòng tự thêm getters/setters cho đầy đủ các trường)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(Integer dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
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

    public RoomModel getRoom() {
        return room;
    }

    public void setRoom(RoomModel room) {
        this.room = room;
    }

    public List<SessionModel> getSessions() {
        return sessions;
    }

    public void setSessions(List<SessionModel> sessions) {
        this.sessions = sessions;
    }
}