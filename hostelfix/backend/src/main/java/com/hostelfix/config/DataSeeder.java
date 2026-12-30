package com.hostelfix.config;
import com.hostelfix.entity.*;
import com.hostelfix.entity.Enums.*;
import com.hostelfix.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component
public class DataSeeder implements CommandLineRunner {
    private final TechnicianRepository technicians;
    private final ComplaintRepository complaints;
    public DataSeeder(TechnicianRepository t, ComplaintRepository c) { technicians = t; complaints = c; }
    public void run(String... args) {
        if (technicians.count() == 0) {
            technicians.save(new Technician("Ramesh", "PLUMBING", "9000000001"));
            technicians.save(new Technician("Suresh", "ELECTRICAL", "9000000002"));
            technicians.save(new Technician("Anitha", "CLEANING", "9000000003"));
            technicians.save(new Technician("Vijay", "INTERNET", "9000000004"));
        }
        if (complaints.count() == 0) {
            seed("Arun", "A-101", Category.PLUMBING, "Bathroom tap leaking", Priority.HIGH);
            seed("Divya", "B-204", Category.ELECTRICAL, "Fan not working", Priority.MEDIUM);
            seed("Karthik", "A-110", Category.INTERNET, "Wi-Fi very slow", Priority.LOW);
            seed("Meena", "C-305", Category.CLEANING, "Corridor not cleaned", Priority.MEDIUM);
            seed("Ravi", "B-118", Category.FURNITURE, "Study table broken", Priority.LOW);
            seed("Priya", "C-210", Category.PLUMBING, "No water in washroom", Priority.HIGH);
        }
    }
    private void seed(String name, String room, Category cat, String desc, Priority p) {
        Complaint c = new Complaint();
        c.setStudentName(name); c.setRoomNo(room); c.setCategory(cat);
        c.setDescription(desc); c.setPriority(p);
        complaints.save(c);
    }
}
