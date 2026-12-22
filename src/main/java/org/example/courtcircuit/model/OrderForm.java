package org.example.courtcircuit.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Delivery address of an order
public class OrderForm {
    @NotBlank
    @Size(max = 100)
    private String recipientFirstName;

    @NotBlank
    @Size(max = 100)
    private String recipientLastName;

    @NotBlank
    @Size(max = 150)
    private String streetName;

    @NotBlank
    @Size(max = 20)
    private String numInStreet;

    // optional
    @Size(max = 20)
    private String box;

    @NotNull
    private Integer localityId;

    public OrderForm() {
    }

    public String getRecipientFirstName() {
        return recipientFirstName;
    }

    public void setRecipientFirstName(String recipientFirstName) {
        this.recipientFirstName = recipientFirstName;
    }

    public String getRecipientLastName() {
        return recipientLastName;
    }

    public void setRecipientLastName(String recipientLastName) {
        this.recipientLastName = recipientLastName;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getNumInStreet() {
        return numInStreet;
    }

    public void setNumInStreet(String numInStreet) {
        this.numInStreet = numInStreet;
    }

    public String getBox() {
        return box;
    }

    public void setBox(String box) {
        this.box = box;
    }

    public Integer getLocalityId() {
        return localityId;
    }

    public void setLocalityId(Integer localityId) {
        this.localityId = localityId;
    }
}
