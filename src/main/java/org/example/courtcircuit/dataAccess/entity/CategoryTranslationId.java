// Written by claude opus 5.5 based on the DB and model
package org.example.courtcircuit.dataAccess.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

// Primary key made of two columns
@Embeddable
public class CategoryTranslationId implements Serializable {
    @Column(name = "category_name")
    private String categoryName;

    @Column(name = "language_code")
    private String languageCode;

    public CategoryTranslationId() {
    }

    public CategoryTranslationId(String categoryName, String languageCode) {
        this.categoryName = categoryName;
        this.languageCode = languageCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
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
        if (!(other instanceof CategoryTranslationId id)) {
            return false;
        }
        return Objects.equals(categoryName, id.categoryName) && Objects.equals(languageCode, id.languageCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(categoryName, languageCode);
    }
}
