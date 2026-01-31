package com.university.universityplatform.service;

import com.university.universityplatform.model.Student;
import com.university.universityplatform.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // ✅ Save or update a student
    public void save(Student student) {
        repository.save(student);
    }

    // ✅ Register method (alias for save, used in controllers)
    public void register(Student student) {
        repository.save(student);
    }

    // Login method
    public Student login(String regNo, String password) {
        return repository.findByRegNoAndPassword(regNo, password);
    }

    // Check if a student exists
    public boolean exists(String regNo) {
        return repository.existsById(regNo);
    }

    // Find all students
    public List<Student> findAll() {
        return repository.findAll();
    }

    // Find student by regNo (used for admin initialization)
    public Student findByRegNo(String regNo) {
        return repository.findByRegNo(regNo);
    }
}
