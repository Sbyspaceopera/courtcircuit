package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.CategoryDataAccess;
import org.example.courtcircuit.dataAccess.dao.ProductDataAccess;
import org.example.courtcircuit.model.Category;
import org.example.courtcircuit.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class CategoryAndProductService {
    private final CategoryDataAccess categoryDataAccess;
    private final ProductDataAccess productDataAccess;

    @Autowired
    public CategoryAndProductService(CategoryDataAccess categoryDataAccess, ProductDataAccess productDataAccess) {
        this.categoryDataAccess = categoryDataAccess;
        this.productDataAccess = productDataAccess;
    }

    public List<Category> getCategories(Locale locale) {
        return categoryDataAccess.getCategories(languageCode(locale));
    }

    // Returns null when the category does not exist
    public Category getCategory(String code, Locale locale) {
        return categoryDataAccess.findByCode(code, languageCode(locale));
    }

    public List<Product> getProducts(Locale locale) {
        return productDataAccess.getProducts(languageCode(locale));
    }

    public List<Product> getProductsByCategory(String categoryCode, Locale locale) {
        return productDataAccess.getProductsByCategory(categoryCode, languageCode(locale));
    }

    // Returns null when the product does not exist
    public Product getProduct(Integer id, Locale locale) {
        return productDataAccess.findById(id, languageCode(locale));
    }

    // Translations exist only in English and French: English for any other language
    String languageCode(Locale locale) {
        return locale.getLanguage().equals("fr") ? "fr" : "en";
    }
}
