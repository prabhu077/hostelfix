package com.hostelfix.entity;
import com.hostelfix.entity.Enums.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "complaints")
public class Complaint {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentName;
    private String roomNo;
    @Enumerated(EnumType.STRING) private Category category;
    private String description;
    @Enumerated(EnumType.STRING) private Priority priority;
    @Enumerated(EnumType.STRING) private Status status = Status.PENDING;
    @ManyToOne private Technician technician;
    private LocalDateTime createdAt = LocalDateTime.now();
    public Complaint() {}
    public Long getId() { return id; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String v) { studentName = v; }
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String v) { roomNo = v; }
    public Category getCategory() { return category; }
    public void setCategory(Category v) { category = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { description = v; }
    public Priority getPriority() { return priority; }
    public void setPriority(Priority v) { priority = v; }
    public Status getStatus() { return status; }
    public void setStatus(Status v) { status = v; }
    public Technician getTechnician() { return technician; }
    public void setTechnician(Technician v) { technician = v; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
