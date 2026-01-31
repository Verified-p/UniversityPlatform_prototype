package com.university.universityplatform.controller;

import com.university.universityplatform.model.Course;
import com.university.universityplatform.model.Student;
import com.university.universityplatform.service.CourseService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminCourseController {

    private final CourseService courseService;

    public AdminCourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/add-course")
    public String addCourseForm(HttpSession session) {
        if (!isAdmin(session)) return "redirect:/dashboard";
        return "add_course";
    }

    @PostMapping("/add-course")
    public String addCourse(Course course, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/dashboard";
        courseService.save(course);
        return "redirect:/dashboard";
    }

    private boolean isAdmin(HttpSession session) {
        Student student = (Student) session.getAttribute("loggedInStudent");
        return student != null && "ADMIN".equalsIgnoreCase(student.getRole());
    }
}
