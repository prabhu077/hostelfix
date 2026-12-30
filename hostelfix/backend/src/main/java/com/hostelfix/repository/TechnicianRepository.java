package com.hostelfix.repository;
import com.hostelfix.entity.Technician;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TechnicianRepository extends JpaRepository<Technician, Long> {}
