package org.example.courtcircuit.dataAccess.dao;

import org.example.courtcircuit.model.Category;

import java.util.List;

public interface CategoryDataAccess {
    List<Category> getCategories(String languageCode);

    // Returns null when the category does not exist
    Category findByCode(String code, String languageCode);
}
