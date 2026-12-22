// Written by claude opus 5.5 based on the DB and model
package org.example.courtcircuit.dataAccess.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "product_translation")
public class ProductTranslationEntity {
    @EmbeddedId
    private ProductTranslationId id;

    // The product_id part of the key also links to the product
    @ManyToOne
    @MapsId("productId")
    @JoinColumn(name = "product_id")
    private ProductEntity product;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    public ProductTranslationEntity() {
    }

    public ProductTranslationId getId() {
        return id;
    }

    public void setId(ProductTranslationId id) {
        this.id = id;
    }

    public ProductEntity getProduct() {
        return product;
    }

    public void setProduct(ProductEntity product) {
        this.product = product;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
