package com.hostelfix.repository;
import com.hostelfix.entity.Complaint;
import com.hostelfix.entity.Enums.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByRoomNoContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrderByCreatedAtDesc(String room, String desc);
    boolean existsByRoomNoIgnoreCaseAndCategoryAndStatusNot(String roomNo, Category category, Status status);
    long countByStatus(Status status);
    long countByPriorityAndStatusNot(Priority priority, Status status);
}
