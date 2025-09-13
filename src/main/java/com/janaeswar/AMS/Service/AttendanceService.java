package com.janaeswar.AMS.Service;

import com.janaeswar.AMS.Entity.Attendance;
import com.janaeswar.AMS.Repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository repo;

    public AttendanceService(AttendanceRepository repo) {
        this.repo = repo;
    }

    public Attendance checkIn(Long empId, String name) {
        return repo.save(new Attendance(empId, name));
    }

    public Attendance checkOut(Long id) {
        Attendance a = repo.findById(id).orElseThrow();
        a.setCheckOutTime(LocalDateTime.now());
        return repo.save(a);
    }

    public List<Attendance> pendingApprovals() {
        return repo.findByStatus("PENDING");
    }

    public Attendance approve(Long id) {
        Attendance a = repo.findById(id).orElseThrow();
        a.setStatus("APPROVED");
        return repo.save(a);
    }

    public List<Attendance> all() {
        return repo.findAll();
    }
}
