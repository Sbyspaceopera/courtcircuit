package org.example.courtcircuit.controller;

import org.example.courtcircuit.service.CategoryAndProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Locale;

@Controller
public class CategoryController {
    private final CategoryAndProductService categoryAndProductService;

    @Autowired
    public CategoryController(CategoryAndProductService categoryAndProductService) {
        this.categoryAndProductService = categoryAndProductService;
    }

    @GetMapping("/categories")
    public String categories(Model model, Locale locale) {
        model.addAttribute("title", "categories.title");
        model.addAttribute("categories", categoryAndProductService.getCategories(locale));

        return "categories";
    }
}
