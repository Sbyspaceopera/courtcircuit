package org.example.courtcircuit.model;

import java.math.BigDecimal;

// One line of the cart page
public class CartLine {
    private final Product product;
    private final int quantity;

    public CartLine(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    // Unit price x quantity
    public BigDecimal getTotal() {
        return product.getUnitPrice().multiply(BigDecimal.valueOf(quantity));
    }
}
