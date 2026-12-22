package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.CategoryDataAccess;
import org.example.courtcircuit.dataAccess.dao.ProductDataAccess;
import org.example.courtcircuit.model.Category;
import org.example.courtcircuit.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class CategoryAndProductService {
    private static final String DEFAULT_LANGUAGE = "en";
    private static final List<String> LANGUAGES = List.of("en", "fr");

    private final CategoryDataAccess categoryDataAccess;
    private final ProductDataAccess productDataAccess;

    @Autowired
    public CategoryAndProductService(CategoryDataAccess categoryDataAccess, ProductDataAccess productDataAccess) {
        this.categoryDataAccess = categoryDataAccess;
        this.productDataAccess = productDataAccess;
    }

    public List<Category> getCategories(Locale locale) {
        String language = languageCode(locale);
        List<Category> categories = new ArrayList<>(categoryDataAccess.getCategories(language));

        // Add the categories that are translated only in the other language
        for (Category other : categoryDataAccess.getCategories(otherLanguage(language))) {
            if (categories.stream().noneMatch(category -> category.getCode().equals(other.getCode()))) {
                categories.add(other);
            }
        }

        return categories;
    }

    // Returns null when the category does not exist
    public Category getCategory(String code, Locale locale) {
        String language = languageCode(locale);
        Category category = categoryDataAccess.findByCode(code, language);

        return category != null ? category : categoryDataAccess.findByCode(code, otherLanguage(language));
    }

    public List<Product> getProducts(Locale locale) {
        String language = languageCode(locale);

        return addMissingProducts(productDataAccess.getProducts(language),
                productDataAccess.getProducts(otherLanguage(language)));
    }

    public List<Product> getProductsByCategory(String categoryCode, Locale locale) {
        String language = languageCode(locale);

        return addMissingProducts(productDataAccess.getProductsByCategory(categoryCode, language),
                productDataAccess.getProductsByCategory(categoryCode, otherLanguage(language)));
    }

    // Returns null when the product does not exist
    public Product getProduct(Integer id, Locale locale) {
        String language = languageCode(locale);
        Product product = productDataAccess.findById(id, language);

        return product != null ? product : productDataAccess.findById(id, otherLanguage(language));
    }

    // Add the products that are translated only in the other language
    private List<Product> addMissingProducts(List<Product> products, List<Product> otherProducts) {
        List<Product> allProducts = new ArrayList<>(products);

        for (Product other : otherProducts) {
            if (allProducts.stream().noneMatch(product -> product.getId().equals(other.getId()))) {
                allProducts.add(other);
            }
        }

        return allProducts;
    }

    private String otherLanguage(String language) {
        return language.equals("fr") ? "en" : "fr";
    }

    // Translations exist only in English and French
    String languageCode(Locale locale) {
        String language = locale.getLanguage();

        return LANGUAGES.contains(language) ? language : DEFAULT_LANGUAGE;
    }
}
