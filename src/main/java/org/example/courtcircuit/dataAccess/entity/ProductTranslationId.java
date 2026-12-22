// Written by claude opus 5.5 based on the DB and model
package org.example.courtcircuit.dataAccess.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

// Primary key made of two columns
@Embeddable
public class ProductTranslationId implements Serializable {
    @Column(name = "product_id")
    private Integer productId;

    @Column(name = "language_code")
    private String languageCode;

    public ProductTranslationId() {
    }

    public ProductTranslationId(Integer productId, String languageCode) {
        this.productId = productId;
        this.languageCode = languageCode;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

    // Required by JPA for a composite key
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductTranslationId id)) {
            return false;
        }
        return Objects.equals(productId, id.productId) && Objects.equals(languageCode, id.languageCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, languageCode);
    }
}
