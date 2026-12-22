package org.example.courtcircuit.controller;

import jakarta.validation.Valid;
import org.example.courtcircuit.model.AccountForm;
import org.example.courtcircuit.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/account")
public class AccountController {
    private final AccountService accountService;

    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public String account(Model model, Principal principal) {
        model.addAttribute("accountForm", accountService.createForm(principal.getName()));

        return showForm(model);
    }

    @PostMapping
    public String update(Model model, Principal principal,
                         @Valid @ModelAttribute("accountForm") AccountForm form,
                         BindingResult errors) {
        if (!errors.hasFieldErrors("localityId") && !accountService.localityExists(form.getLocalityId())) {
            errors.rejectValue("localityId", "UnknownLocality");
        }

        if (errors.hasErrors()) {
            return showForm(model);
        }

        accountService.update(principal.getName(), form);

        return "redirect:/account?saved";
    }

    private String showForm(Model model) {
        model.addAttribute("title", "nav.account");
        model.addAttribute("localities", accountService.getLocalities());

        return "account";
    }
}
