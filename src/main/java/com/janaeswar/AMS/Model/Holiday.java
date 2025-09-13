package com.janaeswar.AMS.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Holiday {

    @Id
    private Long id;

    private String holidayName;
    private LocalDate holidayDate;

    public Holiday() {
    }

    public Holiday(Long id, String holidayName, LocalDate holidayDate) {
        this.id = id;
        this.holidayName = holidayName;
        this.holidayDate = holidayDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHolidayName() {
        return holidayName;
    }

    public void setHolidayName(String holidayName) {
        this.holidayName = holidayName;
    }

    public LocalDate getHolidayDate() {
        return holidayDate;
    }

    public void setHolidayDate(LocalDate holidayDate) {
        this.holidayDate = holidayDate;
    }
}
