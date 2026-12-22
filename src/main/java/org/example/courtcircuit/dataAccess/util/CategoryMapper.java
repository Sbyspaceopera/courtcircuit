package org.example.courtcircuit.dataAccess.util;

import org.example.courtcircuit.dataAccess.entity.CategoryTranslationEntity;
import org.example.courtcircuit.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    // translate the category translation into category
    @Mapping(source = "id.categoryName", target = "code")
    Category categoryTranslationEntityToCategoryModel(CategoryTranslationEntity categoryTranslationEntity);
}
