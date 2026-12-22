package org.example.courtcircuit.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CartForm {
    @NotNull
    private Integer productId;

    @NotNull
    @Min(1)
    @Max(Cart.MAX_QUANTITY)
    private Integer quantity;

    public CartForm() {
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}