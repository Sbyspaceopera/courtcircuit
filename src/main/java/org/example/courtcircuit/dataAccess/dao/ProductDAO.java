package org.example.courtcircuit.dataAccess.dao;

import org.example.courtcircuit.dataAccess.entity.ProductTranslationId;
import org.example.courtcircuit.dataAccess.repository.ProductTranslationRepository;
import org.example.courtcircuit.dataAccess.util.ProductMapper;
import org.example.courtcircuit.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductDAO implements ProductDataAccess {
    private final ProductTranslationRepository productTranslationRepository;
    private final ProductMapper productMapper;

    @Autowired
    public ProductDAO(ProductTranslationRepository productTranslationRepository, ProductMapper productMapper) {
        this.productTranslationRepository = productTranslationRepository;
        this.productMapper = productMapper;
    }

    @Override
    public List<Product> getProducts(String languageCode) {
        return productTranslationRepository.findByIdLanguageCodeOrderByNameAsc(languageCode)
                .stream()
                .map(productMapper::productTranslationEntityToProductModel)
                .toList();
    }

    @Override
    public List<Product> getProductsByCategory(String categoryCode, String languageCode) {
        return productTranslationRepository
                .findByIdLanguageCodeAndProductCategoryNameOrderByNameAsc(languageCode, categoryCode)
                .stream()
                .map(productMapper::productTranslationEntityToProductModel)
                .toList();
    }

    @Override
    public Product findById(Integer id, String languageCode) {
        return productTranslationRepository.findById(new ProductTranslationId(id, languageCode))
                .map(productMapper::productTranslationEntityToProductModel)
                .orElse(null);
    }
}
