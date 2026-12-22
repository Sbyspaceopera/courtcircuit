package org.example.courtcircuit.dataAccess.repository;

import org.example.courtcircuit.dataAccess.entity.ProductTranslationEntity;
import org.example.courtcircuit.dataAccess.entity.ProductTranslationId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductTranslationRepository extends JpaRepository<ProductTranslationEntity, ProductTranslationId> {
    // get translation
    List<ProductTranslationEntity> findByIdLanguageCodeOrderByNameAsc(String languageCode);

    // get filtered translation
    List<ProductTranslationEntity> findByIdLanguageCodeAndProductCategoryNameOrderByNameAsc(String languageCode,
                                                                                          String categoryName);
}
