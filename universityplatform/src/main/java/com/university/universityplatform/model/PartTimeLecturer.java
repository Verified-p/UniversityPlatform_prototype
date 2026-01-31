package com.university.universityplatform.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PartTimeLecturer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <-- auto-generated ID
    private Long id;

    private String name;
    private int hoursWorked;
    private double ratePerHour;

    public PartTimeLecturer() {}

    public PartTimeLecturer(String name, int hoursWorked, double ratePerHour) {
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.ratePerHour = ratePerHour;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(int hoursWorked) { this.hoursWorked = hoursWorked; }

    public double getRatePerHour() { return ratePerHour; }
    public void setRatePerHour(double ratePerHour) { this.ratePerHour = ratePerHour; }
}
