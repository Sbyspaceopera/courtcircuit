package org.example.courtcircuit.dataAccess.dao;

import org.example.courtcircuit.dataAccess.entity.CategoryTranslationId;
import org.example.courtcircuit.dataAccess.repository.CategoryTranslationRepository;
import org.example.courtcircuit.dataAccess.util.CategoryMapper;
import org.example.courtcircuit.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryDAO implements CategoryDataAccess {
    private final CategoryTranslationRepository categoryTranslationRepository;
    private final CategoryMapper categoryMapper;

    @Autowired
    public CategoryDAO(CategoryTranslationRepository categoryTranslationRepository, CategoryMapper categoryMapper) {
        this.categoryTranslationRepository = categoryTranslationRepository;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public List<Category> getCategories(String languageCode) {
        return categoryTranslationRepository.findByIdLanguageCodeOrderByNameAsc(languageCode)
                .stream()
                .map(categoryMapper::categoryTranslationEntityToCategoryModel)
                .toList();
    }

    @Override
    public Category findByCode(String code, String languageCode) {
        return categoryTranslationRepository.findById(new CategoryTranslationId(code, languageCode))
                .map(categoryMapper::categoryTranslationEntityToCategoryModel)
                .orElse(null);
    }
}
