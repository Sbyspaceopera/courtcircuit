// written by claude Opus 5.5 based on the BD, the labos and the entity
package org.example.courtcircuit.model;

public class Category {
    // Code used in URLs and in the database, e.g. "fruit"
    private String code;
    // Name in the user's language, e.g. "Fruits"
    private String name;

    public Category() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
