package com.hostelfix.controller;
import com.hostelfix.dto.Dtos.DashboardResponse;
import com.hostelfix.service.ComplaintService;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class DashboardController {
    private final ComplaintService service;
    public DashboardController(ComplaintService s) { service = s; }
    @GetMapping public DashboardResponse dashboard() { return service.dashboard(); }
}
