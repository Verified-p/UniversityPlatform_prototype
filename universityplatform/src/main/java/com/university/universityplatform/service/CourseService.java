package com.university.universityplatform.service;

import com.university.universityplatform.model.Course;
import com.university.universityplatform.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    // Return all courses
    public List<Course> findAll() {
        return repository.findAll();
    }

    // Save a course to the database
    public void save(Course course) {
        repository.save(course);
    }

    // Optional: find a course by code
    public Course findByCourseCode(String courseCode) {
        return repository.findById(courseCode).orElse(null);
    }
}
