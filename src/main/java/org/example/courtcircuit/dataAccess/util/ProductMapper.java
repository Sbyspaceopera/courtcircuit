package org.example.courtcircuit.dataAccess.util;

import org.example.courtcircuit.dataAccess.entity.ProductTranslationEntity;
import org.example.courtcircuit.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    // Combines a product and its translation into one Product
    @Mapping(source = "product.id", target = "id")
    @Mapping(source = "product.unitPrice", target = "unitPrice")
    @Mapping(source = "product.imageUrl", target = "imageUrl")
    @Mapping(source = "product.inStock", target = "inStock")
    @Mapping(source = "product.categoryName", target = "categoryCode")
    @Mapping(source = "product.producer.name", target = "producerName")
    @Mapping(source = "product.producer.locality.name", target = "producerLocality")
    Product productTranslationEntityToProductModel(ProductTranslationEntity productTranslationEntity);
}
