package org.example.courtcircuit.controller;

import org.example.courtcircuit.model.Category;
import org.example.courtcircuit.service.CategoryAndProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;

@Controller
public class CatalogController {
    private final CategoryAndProductService categoryAndProductService;

    @Autowired
    public CatalogController(CategoryAndProductService categoryAndProductService) {
        this.categoryAndProductService = categoryAndProductService;
    }

    // /catalog lists every product, /catalog?category=fruit only that category
    @GetMapping("/catalog")
    public String catalog(Model model, Locale locale,
                          @RequestParam(name = "category", required = false) String categoryCode) {
        if (categoryCode == null) {
            model.addAttribute("title", "nav.catalog");
            model.addAttribute("products", categoryAndProductService.getProducts(locale));

            return "catalog";
        }

        Category category = categoryAndProductService.getCategory(categoryCode, locale);

        if (category == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        model.addAttribute("title", category.getName());
        model.addAttribute("category", category);
        model.addAttribute("products", categoryAndProductService.getProductsByCategory(categoryCode, locale));

        return "catalog";
    }
}
