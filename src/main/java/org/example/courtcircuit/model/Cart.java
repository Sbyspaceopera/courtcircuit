package org.example.courtcircuit.model;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

// Kept in the session: only ids and quantities, names and prices are read from the database
public class Cart implements Serializable {
    public static final int MAX_QUANTITY = 99;

    // product id -> quantity
    private final Map<Integer, Integer> quantities = new LinkedHashMap<>();

    public Cart() {
    }

    public Map<Integer, Integer> getQuantities() {
        return quantities;
    }

    // Adds to the quantity already in the cart, without going over the maximum
    public void addProduct(Integer productId, int quantity) {
        int current = quantities.getOrDefault(productId, 0);

        quantities.put(productId, Math.min(current + quantity, MAX_QUANTITY));
    }

    // Replaces the quantity
    public void setQuantity(Integer productId, int quantity) {
        quantities.put(productId, quantity);
    }

    public void removeProduct(Integer productId) {
        quantities.remove(productId);
    }

    public void clear() {
        quantities.clear();
    }
}
