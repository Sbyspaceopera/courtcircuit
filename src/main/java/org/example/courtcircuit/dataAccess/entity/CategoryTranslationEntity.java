// Written by claude opus 5.5 based on the DB and model
package org.example.courtcircuit.dataAccess.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "category_translation")
public class CategoryTranslationEntity {
    @EmbeddedId
    private CategoryTranslationId id;

    @Column(name = "name")
    private String name;

    public CategoryTranslationEntity() {
    }

    public CategoryTranslationId getId() {
        return id;
    }

    public void setId(CategoryTranslationId id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
