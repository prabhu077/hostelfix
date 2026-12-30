package com.hostelfix.controller;
import com.hostelfix.dto.Dtos.*;
import com.hostelfix.entity.Enums.*;
import com.hostelfix.service.ComplaintService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "http://localhost:5173")
public class ComplaintController {
    private final ComplaintService service;
    public ComplaintController(ComplaintService s) { service = s; }
    @GetMapping
    public List<ComplaintResponse> list(@RequestParam(required = false) String search,
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) Priority priority,
            @RequestParam(required = false) Category category) {
        return service.list(search, status, priority, category);
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ComplaintResponse create(@Valid @RequestBody ComplaintRequest r) { return service.create(r); }
    @PutMapping("/{id}")
    public ComplaintResponse update(@PathVariable Long id, @Valid @RequestBody ComplaintRequest r) { return service.update(id, r); }
    @PatchMapping("/{id}/assign")
    public ComplaintResponse assign(@PathVariable Long id, @Valid @RequestBody AssignRequest r) { return service.assign(id, r.technicianId()); }
    @PatchMapping("/{id}/status")
    public ComplaintResponse status(@PathVariable Long id, @Valid @RequestBody StatusRequest r) { return service.changeStatus(id, r.status()); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
