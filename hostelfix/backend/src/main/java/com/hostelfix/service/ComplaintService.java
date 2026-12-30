package com.hostelfix.service;
import com.hostelfix.dto.Dtos.*;
import com.hostelfix.entity.*;
import com.hostelfix.entity.Enums.*;
import com.hostelfix.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
public class ComplaintService {
    private final ComplaintRepository complaints;
    private final TechnicianRepository technicians;
    public ComplaintService(ComplaintRepository c, TechnicianRepository t) { complaints = c; technicians = t; }

    public List<ComplaintResponse> list(String search, Status status, Priority priority, Category category) {
        List<Complaint> all = (search == null || search.isBlank())
            ? complaints.findAll()
            : complaints.findByRoomNoContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrderByCreatedAtDesc(search, search);
        return all.stream()
            .filter(c -> status == null || c.getStatus() == status)
            .filter(c -> priority == null || c.getPriority() == priority)
            .filter(c -> category == null || c.getCategory() == category)
            .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
            .map(this::toResponse).toList();
    }
    public ComplaintResponse create(ComplaintRequest r) {
        // Edge case: same room + same category already open = duplicate
        if (complaints.existsByRoomNoIgnoreCaseAndCategoryAndStatusNot(r.roomNo(), r.category(), Status.RESOLVED))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An open complaint already exists for this room and category");
        Complaint c = new Complaint();
        apply(c, r);
        return toResponse(complaints.save(c));
    }
    public ComplaintResponse update(Long id, ComplaintRequest r) {
        Complaint c = get(id);
        if (c.getStatus() == Status.RESOLVED)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Resolved complaint cannot be edited");
        apply(c, r);
        return toResponse(complaints.save(c));
    }
    public ComplaintResponse assign(Long id, Long technicianId) {
        Complaint c = get(id);
        if (c.getStatus() == Status.RESOLVED)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Resolved complaint cannot be assigned");
        Technician t = technicians.findById(technicianId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Technician not found"));
        c.setTechnician(t);
        c.setStatus(Status.ASSIGNED);
        return toResponse(complaints.save(c));
    }
    public ComplaintResponse changeStatus(Long id, Status next) {
        Complaint c = get(id);
        // Edge case: work cannot start before a technician is assigned
        if (next == Status.IN_PROGRESS && c.getTechnician() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Assign a technician before starting work");
        if (c.getStatus() == Status.RESOLVED && next != Status.RESOLVED)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Resolved complaint cannot move back");
        c.setStatus(next);
        return toResponse(complaints.save(c));
    }
    public void delete(Long id) { complaints.delete(get(id)); }
    public DashboardResponse dashboard() {
        return new DashboardResponse(complaints.count(),
            complaints.countByStatus(Status.PENDING),
            complaints.countByStatus(Status.ASSIGNED),
            complaints.countByStatus(Status.IN_PROGRESS),
            complaints.countByStatus(Status.RESOLVED),
            complaints.countByPriorityAndStatusNot(Priority.HIGH, Status.RESOLVED));
    }
    private Complaint get(Long id) {
        return complaints.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Complaint not found"));
    }
    private void apply(Complaint c, ComplaintRequest r) {
        c.setStudentName(r.studentName().trim());
        c.setRoomNo(r.roomNo().trim());
        c.setCategory(r.category());
        c.setDescription(r.description().trim());
        c.setPriority(r.priority());
    }
    private ComplaintResponse toResponse(Complaint c) {
        return new ComplaintResponse(c.getId(), c.getStudentName(), c.getRoomNo(), c.getCategory(),
            c.getDescription(), c.getPriority(), c.getStatus(),
            c.getTechnician() == null ? null : c.getTechnician().getId(),
            c.getTechnician() == null ? null : c.getTechnician().getName(),
            c.getCreatedAt());
    }
}
