package org.example.courtcircuit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloWorldController {
    @GetMapping("/home")
    public String hello(Model model) {
        model.addAttribute("title", "Courcircuit");

        return "home";
    }
}
