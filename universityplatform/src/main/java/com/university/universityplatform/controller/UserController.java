package com.university.universityplatform.controller;

import com.university.universityplatform.model.Student;
import com.university.universityplatform.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    private final StudentService service;

    public UserController(StudentService service) {
        this.service = service;
    }

    // =====================
    // LOGIN
    // =====================
    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String regNo,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {

        Student student = service.login(regNo, password);

        if (student == null) {
            model.addAttribute("error", "Invalid registration number or password");
            return "login";
        }

        // ✅ Store ONLY the student in session
        session.setAttribute("loggedInStudent", student);

        return "redirect:/dashboard";
    }

    // =====================
    // LOGOUT
    // =====================
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
