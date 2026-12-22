package org.example.courtcircuit.dataAccess.repository;

import org.example.courtcircuit.dataAccess.entity.CategoryTranslationEntity;
import org.example.courtcircuit.dataAccess.entity.CategoryTranslationId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryTranslationRepository extends JpaRepository<CategoryTranslationEntity, CategoryTranslationId> {
    List<CategoryTranslationEntity> findByIdLanguageCodeOrderByNameAsc(String languageCode);
}
