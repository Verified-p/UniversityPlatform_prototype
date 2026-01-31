package com.university.universityplatform.controller;

import com.university.universityplatform.service.LecturerService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LecturerController {

    private final LecturerService service;

    public LecturerController(LecturerService service) {
        this.service = service;
    }

    @GetMapping("/lecturer/payables")
    public String viewPayables(Model model, HttpSession session) {

        if (session.getAttribute("loggedInStudent") == null) {
            return "redirect:/login";
        }

        model.addAttribute("fullTimeLecturers", service.getAllFullTimeLecturers());
        model.addAttribute("partTimeLecturers", service.getAllPartTimeLecturers());

        return "payables";
    }
}
