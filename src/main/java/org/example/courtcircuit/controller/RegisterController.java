package org.example.courtcircuit.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.example.courtcircuit.configuration.WebSecurityConfiguration;
import org.example.courtcircuit.model.RegisterForm;
import org.example.courtcircuit.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.nio.charset.StandardCharsets;

@Controller
@RequestMapping("/register")
public class RegisterController {
    // BCrypt cannot hash more than 72 bytes (an accented letter takes 2 bytes)
    private static final int MAX_PASSWORD_BYTES = 72;

    private final RegisterService registerService;

    @Autowired
    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }

    @GetMapping
    public String register(Model model) {
        model.addAttribute("registerForm", new RegisterForm());

        return showForm(model);
    }

    @PostMapping
    public String register(Model model,
                           @Valid @ModelAttribute("registerForm") RegisterForm form,
                           BindingResult errors,
                           HttpServletRequest request) {
        // Checks that annotations cannot do, only on fields that are valid so far
        if (!errors.hasFieldErrors("password")) {
            if (form.getPassword().getBytes(StandardCharsets.UTF_8).length > MAX_PASSWORD_BYTES) {
                errors.rejectValue("password", "PasswordTooLong");
            } else if (!form.getPassword().equals(form.getConfirmPassword())) {
                errors.rejectValue("confirmPassword", "PasswordMismatch");
            }
        }

        if (!errors.hasFieldErrors("username") && registerService.isUsernameTaken(form.getUsername())) {
            errors.rejectValue("username", "UsernameTaken");
        }

        if (!errors.hasFieldErrors("localityId") && !registerService.localityExists(form.getLocalityId())) {
            errors.rejectValue("localityId", "UnknownLocality");
        }

        if (errors.hasErrors()) {
            return showForm(model);
        }

        registerService.register(form);

        try {
            // Logs the new user in with the password they just chose
            request.login(form.getUsername(), form.getPassword());
            request.changeSessionId();
        } catch (ServletException e) {
            // Account created but login failed: let them log in by hand
            return "redirect:" + WebSecurityConfiguration.LOGIN_PAGE_URL;
        }

        return "redirect:/";
    }

    private String showForm(Model model) {
        model.addAttribute("title", "register.title");
        model.addAttribute("localities", registerService.getLocalities());

        return "register";
    }
}
