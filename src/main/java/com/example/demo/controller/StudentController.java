package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/student")
    public String studentDetails(Model model) {

        model.addAttribute("name", "Arun");
        model.addAttribute("course", "Java Full Stack");
        model.addAttribute("city", "Vellore");

        return "student";
    }
}
