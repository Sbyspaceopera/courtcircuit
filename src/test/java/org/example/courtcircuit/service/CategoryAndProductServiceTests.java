// Written by claude Opus 5.5
package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.CategoryDataAccess;
import org.example.courtcircuit.dataAccess.dao.ProductDataAccess;
import org.example.courtcircuit.model.Category;
import org.example.courtcircuit.model.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryAndProductServiceTests {
    @Mock
    private CategoryDataAccess categoryDataAccess;

    @Mock
    private ProductDataAccess productDataAccess;

    @InjectMocks
    private CategoryAndProductService categoryAndProductService;

    @Test
    void languageCodeFallsBackToEnglish() {
        assertEquals("fr", categoryAndProductService.languageCode(Locale.FRENCH));
        assertEquals("fr", categoryAndProductService.languageCode(Locale.CANADA_FRENCH));
        assertEquals("en", categoryAndProductService.languageCode(Locale.ENGLISH));
        assertEquals("en", categoryAndProductService.languageCode(Locale.GERMAN));
    }

    @Test
    void getCategoriesUsesUserLanguage() {
        List<Category> categories = List.of(new Category());
        when(categoryDataAccess.getCategories("fr")).thenReturn(categories);

        assertEquals(categories, categoryAndProductService.getCategories(Locale.FRENCH));
    }

    @Test
    void getCategoryReturnsNullWhenUnknown() {
        assertNull(categoryAndProductService.getCategory("unknown", Locale.ENGLISH));
    }

    @Test
    void getProductsByCategoryUsesCategoryAndLanguage() {
        List<Product> products = List.of(new Product());
        when(productDataAccess.getProductsByCategory("fruit", "en")).thenReturn(products);

        assertEquals(products, categoryAndProductService.getProductsByCategory("fruit", Locale.GERMAN));
    }

    @Test
    void getProductUsesIdAndLanguage() {
        Product product = new Product();
        when(productDataAccess.findById(1, "fr")).thenReturn(product);

        assertSame(product, categoryAndProductService.getProduct(1, Locale.FRENCH));
    }

    @Test
    void getProductUsesOtherLanguageWhenTranslationIsMissing() {
        Product product = new Product();
        when(productDataAccess.findById(1, "en")).thenReturn(null);
        when(productDataAccess.findById(1, "fr")).thenReturn(product);

        assertSame(product, categoryAndProductService.getProduct(1, Locale.ENGLISH));
    }

    @Test
    void getProductsAddsOnlyMissingTranslations() {
        Product apples = createProduct(1);
        Product pommes = createProduct(1);
        Product poires = createProduct(2);
        when(productDataAccess.getProducts("en")).thenReturn(List.of(apples));
        when(productDataAccess.getProducts("fr")).thenReturn(List.of(pommes, poires));

        assertEquals(List.of(apples, poires), categoryAndProductService.getProducts(Locale.ENGLISH));
    }

    private Product createProduct(Integer id) {
        Product product = new Product();
        product.setId(id);

        return product;
    }

    @Test
    void getProductReturnsNullWhenUnknown() {
        assertNull(categoryAndProductService.getProduct(999, Locale.ENGLISH));
    }
}
