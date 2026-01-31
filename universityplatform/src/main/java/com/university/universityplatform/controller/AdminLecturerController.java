package com.university.universityplatform.controller;

import com.university.universityplatform.model.FullTimeLecturer;
import com.university.universityplatform.model.PartTimeLecturer;
import com.university.universityplatform.model.Student;
import com.university.universityplatform.service.FullTimeLecturerService;
import com.university.universityplatform.service.PartTimeLecturerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminLecturerController {

    private final FullTimeLecturerService fullTimeService;
    private final PartTimeLecturerService partTimeService;

    public AdminLecturerController(
            FullTimeLecturerService fullTimeService,
            PartTimeLecturerService partTimeService) {
        this.fullTimeService = fullTimeService;
        this.partTimeService = partTimeService;
    }

    @GetMapping("/add-lecturer")
    public String addLecturerForm(HttpSession session) {
        if (!isAdmin(session)) return "redirect:/dashboard";
        return "add_lecturer";
    }

    @PostMapping("/add-fulltime")
    public String addFullTime(FullTimeLecturer lecturer, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/dashboard";
        fullTimeService.save(lecturer);
        return "redirect:/dashboard";
    }

    @PostMapping("/add-parttime")
    public String addPartTime(PartTimeLecturer lecturer, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/dashboard";
        partTimeService.save(lecturer);
        return "redirect:/dashboard";
    }

    private boolean isAdmin(HttpSession session) {
        Student student = (Student) session.getAttribute("loggedInStudent");
        return student != null && "ADMIN".equalsIgnoreCase(student.getRole());
    }
}
