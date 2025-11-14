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
// import jakarta.persistence.Temporal;
// import jakarta.persistence.TemporalType;

@Entity
@Table(name = "sessions")
public class SessionModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // @Temporal(TemporalType.DATE) // Có thể dùng để chỉ định rõ là DATE
    @Column(nullable = false)
    private Date sessionDate;

    // @Temporal(TemporalType.TIME) // Có thể dùng để chỉ định rõ là TIME
    @Column(nullable = false)
    private Date startTime;

    // @Temporal(TemporalType.TIME)
    @Column(nullable = false)
    private Date endTime;

    @Column(nullable = false)
    private String status = "scheduled"; // Xử lý defaultValue

    // Từ 'timestamps: true'
    private Date created_at;
    private Date updated_at;

    // --- CÁC QUAN HỆ ---

    // belongsTo(models.Subject, { foreignKey: 'subjectId' });
    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private SubjectModel subject;

    // belongsTo(models.SubjectSchedule, { foreignKey: 'scheduleId' });
    @ManyToOne
    @JoinColumn(name = "schedule_id", nullable = true) // allowNull: true
    private SubjectScheduleModel subjectSchedule;

    // belongsTo(models.Room, { foreignKey: 'roomId' });
    @ManyToOne
    @JoinColumn(name = "room_id", nullable = true) // allowNull: true
    private RoomModel room;

    // hasMany(models.AttendanceStudent, { foreignKey: 'sessionId' });
    @OneToMany(mappedBy = "session")
    @JsonIgnore
    private List<AttendanceStudentModel> attendanceStudents;

    // hasMany(models.TeacherAttendance, { foreignKey: 'sessionId' });
    @OneToMany(mappedBy = "session")
    @JsonIgnore
    private List<TeacherAttendanceModel> teacherAttendances;
    
    // hasMany(models.Feedback, { foreignKey: 'sessionId' });
    @OneToMany(mappedBy = "session")
    @JsonIgnore
    private List<FeedbackModel> feedbacks;

    // Getters and Setters (tự sinh ra cho tất cả các trường)
    // ... (Vui lòng tự thêm getters/setters cho đầy đủ các trường)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(Date sessionDate) {
        this.sessionDate = sessionDate;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public SubjectScheduleModel getSubjectSchedule() {
        return subjectSchedule;
    }

    public void setSubjectSchedule(SubjectScheduleModel subjectSchedule) {
        this.subjectSchedule = subjectSchedule;
    }

    public RoomModel getRoom() {
        return room;
    }

    public void setRoom(RoomModel room) {
        this.room = room;
    }

    public List<AttendanceStudentModel> getAttendanceStudents() {
        return attendanceStudents;
    }

    public void setAttendanceStudents(List<AttendanceStudentModel> attendanceStudents) {
        this.attendanceStudents = attendanceStudents;
    }

    public List<TeacherAttendanceModel> getTeacherAttendances() {
        return teacherAttendances;
    }

    public void setTeacherAttendances(List<TeacherAttendanceModel> teacherAttendances) {
        this.teacherAttendances = teacherAttendances;
    }

    public List<FeedbackModel> getFeedbacks() {
        return feedbacks;
    }

    public void setFeedbacks(List<FeedbackModel> feedbacks) {
        this.feedbacks = feedbacks;
    }
}