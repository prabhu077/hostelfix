package com.hostelfix.dto;
import com.hostelfix.entity.Enums.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
public class Dtos {
    public record ComplaintRequest(
        @NotBlank String studentName,
        @NotBlank String roomNo,
        @NotNull Category category,
        @NotBlank String description,
        @NotNull Priority priority) {}
    public record AssignRequest(@NotNull Long technicianId) {}
    public record StatusRequest(@NotNull Status status) {}
    public record TechnicianRequest(@NotBlank String name, @NotBlank String specialization, @NotBlank String phone) {}
    public record ComplaintResponse(Long id, String studentName, String roomNo, Category category,
        String description, Priority priority, Status status, Long technicianId,
        String technicianName, LocalDateTime createdAt) {}
    public record DashboardResponse(long total, long pending, long assigned, long inProgress, long resolved, long highPriorityOpen) {}
}
