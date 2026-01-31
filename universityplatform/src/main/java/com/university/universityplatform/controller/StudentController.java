package com.university.universityplatform.controller;

import com.university.universityplatform.model.Student;
import com.university.universityplatform.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Registration form
    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(Student student, Model model) {
        if (service.exists(student.getRegNo())) {
            model.addAttribute("error", "Student with this registration number already exists");
            return "register";
        }

        // Use save() method from StudentService
        service.save(student);
        return "redirect:/login";
    }

    // Admin: view all students
    @GetMapping("/admin/students")
    public String listStudents(Model model, HttpSession session) {
        Student loggedIn = (Student) session.getAttribute("loggedInStudent");

        // Block access if not logged in
        if (loggedIn == null) {
            return "redirect:/login";
        }

        // Only allow admin to view
        if (!"ADMIN".equalsIgnoreCase(loggedIn.getRole())) {
            return "redirect:/dashboard";
        }

        model.addAttribute("students", service.findAll());
        return "students"; // students.html template
    }
}
