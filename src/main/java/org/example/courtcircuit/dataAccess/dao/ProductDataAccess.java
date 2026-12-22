package org.example.courtcircuit.dataAccess.dao;

import org.example.courtcircuit.model.Product;

import java.util.List;

public interface ProductDataAccess {
    List<Product> getProducts(String languageCode);

    List<Product> getProductsByCategory(String categoryCode, String languageCode);

    // Returns null when the product does not exist
    Product findById(Integer id, String languageCode);
}
