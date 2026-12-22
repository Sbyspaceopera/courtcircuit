package org.example.courtcircuit.controller;

import org.example.courtcircuit.model.Product;
import org.example.courtcircuit.service.CategoryAndProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;

@Controller
public class ProductController {
    private final CategoryAndProductService categoryAndProductService;

    @Autowired
    public ProductController(CategoryAndProductService categoryAndProductService) {
        this.categoryAndProductService = categoryAndProductService;
    }

    @GetMapping("/product/{id}")
    public String product(@PathVariable("id") Integer id, Model model, Locale locale) {
        Product product = categoryAndProductService.getProduct(id, locale);

        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        model.addAttribute("title", product.getName());
        model.addAttribute("product", product);
        model.addAttribute("category", categoryAndProductService.getCategory(product.getCategoryCode(), locale));

        return "product";
    }
}