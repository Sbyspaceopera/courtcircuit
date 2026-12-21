package org.example.courtcircuit.controller;

import jakarta.validation.Valid;
import org.example.courtcircuit.model.RegisterForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterController {
    @GetMapping
    public String register(Model model) {
        model.addAttribute("title", "Sign up");
        model.addAttribute("registerForm", new RegisterForm());

        return "register";
    }

    @PostMapping
    public String register(Model model,
                           @Valid @ModelAttribute("registerForm") RegisterForm form,
                           BindingResult errors) {
        if (form.getPassword() != null && !form.getPassword().equals(form.getConfirmPassword())) {
            errors.rejectValue("confirmPassword", "PasswordMismatch");
        }

        if (errors.hasErrors()) {
            model.addAttribute("title", "Sign up");

            return "register";
        }

        // TODO: check that the username is free, hash the password and save the client
        return "redirect:/register?success";
    }
}
