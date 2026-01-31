package com.university.universityplatform.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "students")
public class Student {

    @Id
    private String regNo;

    private String name;
    private String email;
    private String password;

    private String role = "STUDENT"; // default role

    @ManyToMany
    @JoinTable(
        name = "course_student",
        joinColumns = @JoinColumn(name = "student_reg_no"),
        inverseJoinColumns = @JoinColumn(name = "course_code")
    )
    private Set<Course> courses = new HashSet<>();

    // Default constructor
    public Student() {}

    // Constructor for regular student
    public Student(String regNo, String name, String email, String password) {
        this.regNo = regNo;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = "STUDENT";
    }

    // Constructor with role (useful for admin)
    public Student(String regNo, String name, String email, String password, String role) {
        this.regNo = regNo;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Getters and setters
    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Set<Course> getCourses() { return courses; }
    public void setCourses(Set<Course> courses) { this.courses = courses; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
