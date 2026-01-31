package com.university.universityplatform.controller;

import com.university.universityplatform.service.CourseService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public String listCourses(Model model, HttpSession session) {
        // Only allow logged-in students
        if (session.getAttribute("loggedInStudent") == null) {
            return "redirect:/login";
        }

        // Fetch all courses
        model.addAttribute("courses", courseService.findAll());
        return "courses";  // Thymeleaf template
    }
}
