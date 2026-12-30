package com.hostelfix.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "technicians")
public class Technician {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String specialization;
    private String phone;
    public Technician() {}
    public Technician(String name, String specialization, String phone) {
        this.name = name; this.specialization = specialization; this.phone = phone;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getPhone() { return phone; }
}
