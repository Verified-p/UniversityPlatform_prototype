package com.university.universityplatform.repository;

import com.university.universityplatform.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, String> {
    Student findByRegNoAndPassword(String regNo, String password);
    Student findByRegNo(String regNo); // Added for admin lookup
}
