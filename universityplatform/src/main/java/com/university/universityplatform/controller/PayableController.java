package com.university.universityplatform.controller;

import com.university.universityplatform.model.Student;
import com.university.universityplatform.service.FullTimeLecturerService;
import com.university.universityplatform.service.PartTimeLecturerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PayableController {

    private final FullTimeLecturerService fullTimeService;
    private final PartTimeLecturerService partTimeService;

    public PayableController(
            FullTimeLecturerService fullTimeService,
            PartTimeLecturerService partTimeService) {
        this.fullTimeService = fullTimeService;
        this.partTimeService = partTimeService;
    }

    @GetMapping("/admin/payables")
    public String viewPayables(Model model, HttpSession session) {

        Student student = (Student) session.getAttribute("loggedInStudent");

        if (student == null || !"ADMIN".equalsIgnoreCase(student.getRole())) {
            return "redirect:/dashboard";
        }

        model.addAttribute("fullTimeLecturers", fullTimeService.findAll());
        model.addAttribute("partTimeLecturers", partTimeService.findAll());

        return "payables";
    }
}
