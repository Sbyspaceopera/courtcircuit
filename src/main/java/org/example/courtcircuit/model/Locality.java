// written by claude Opus 5.5 based on the BD, the labos and the register page
package org.example.courtcircuit.model;

public class Locality {
    private Integer id;
    private String name;
    private String zipCode;
    private String country;

    public Locality() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
