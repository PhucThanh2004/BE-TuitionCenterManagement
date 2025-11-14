package net.javaguides.project_backend.model;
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
@Table(name = "rooms")
public class RoomModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer seatCapacity;

    // Từ 'timestamps: true'
    private Date created_at;
    private Date updated_at;

    // Quan hệ: Room.hasMany(models.SubjectSchedule, { foreignKey: 'roomId' });
    @OneToMany(mappedBy = "room") // "room" là tên trường trong SubjectScheduleModel
    @JsonIgnore
    private List<SubjectScheduleModel> subjectSchedules;

    // Quan hệ: Room.hasMany(models.Session, { foreignKey: 'roomId' });
    @OneToMany(mappedBy = "room") // "room" là tên trường trong SessionModel
    @JsonIgnore
    private List<SessionModel> sessions;

    // Getters and Setters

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

    public Integer getSeatCapacity() {
        return seatCapacity;
    }

    public void setSeatCapacity(Integer seatCapacity) {
        this.seatCapacity = seatCapacity;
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

    public List<SubjectScheduleModel> getSubjectSchedules() {
        return subjectSchedules;
    }

    public void setSubjectSchedules(List<SubjectScheduleModel> subjectSchedules) {
        this.subjectSchedules = subjectSchedules;
    }

    public List<SessionModel> getSessions() {
        return sessions;
    }

    public void setSessions(List<SessionModel> sessions) {
        this.sessions = sessions;
    }
}