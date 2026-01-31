package com.university.universityplatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.university.universityplatform.model.Course;

public interface CourseRepository extends JpaRepository<Course, String> {}
