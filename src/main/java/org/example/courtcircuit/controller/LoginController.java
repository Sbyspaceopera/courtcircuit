package org.example.courtcircuit.controller;

import org.example.courtcircuit.configuration.WebSecurityConfiguration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(WebSecurityConfiguration.LOGIN_PAGE_URL)
public class LoginController {
    // No POST method: Spring Security handles the form submission
    @GetMapping
    public String login(Model model) {
        model.addAttribute("title", "login.title");

        return "login";
    }
}
