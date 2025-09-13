package com.janaeswar.AMS.Controller;

import com.janaeswar.AMS.Entity.Attendance;
import com.janaeswar.AMS.Service.AttendanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping("/checkin")
    public Attendance checkIn(@RequestParam Long empId, @RequestParam String name) {
        return service.checkIn(empId, name);
    }

    @PostMapping("/checkout/{id}")
    public Attendance checkOut(@PathVariable Long id) {
        return service.checkOut(id);
    }

    @GetMapping
    public List<Attendance> all() {
        return service.all();
    }
}
