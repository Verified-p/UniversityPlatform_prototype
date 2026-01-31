package com.university.universityplatform.controller;

import com.university.universityplatform.model.Student;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        Student student = (Student) session.getAttribute("loggedInStudent");

        // Block access if not logged in
        if (student == null) {
            return "redirect:/login";
        }

        // ✅ ROLE-BASED CHECK (CORRECT WAY)
        boolean isAdmin = "ADMIN".equalsIgnoreCase(student.getRole());

        // Send data to Thymeleaf
        model.addAttribute("student", student);
        model.addAttribute("isAdmin", isAdmin);

        return "dashboard";
    }
}
