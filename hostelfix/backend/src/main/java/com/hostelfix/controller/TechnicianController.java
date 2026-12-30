package com.hostelfix.controller;
import com.hostelfix.dto.Dtos.*;
import com.hostelfix.entity.Technician;
import com.hostelfix.repository.TechnicianRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/technicians")
@CrossOrigin(origins = "http://localhost:5173")
public class TechnicianController {
    private final TechnicianRepository repo;
    public TechnicianController(TechnicianRepository r) { repo = r; }
    @GetMapping public List<Technician> list() { return repo.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Technician create(@Valid @RequestBody TechnicianRequest r) {
        return repo.save(new Technician(r.name(), r.specialization(), r.phone()));
    }
}
