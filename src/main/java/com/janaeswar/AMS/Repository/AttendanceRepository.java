package com.janaeswar.AMS.Repository;

import com.janaeswar.AMS.Entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStatus(String status);
}
