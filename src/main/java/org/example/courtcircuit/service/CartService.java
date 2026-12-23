package org.example.courtcircuit.service;

import org.example.courtcircuit.model.Cart;
import org.example.courtcircuit.model.CartLine;
import org.example.courtcircuit.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class CartService {
    private final CategoryAndProductService categoryAndProductService;

    @Autowired
    public CartService(CategoryAndProductService categoryAndProductService) {
        this.categoryAndProductService = categoryAndProductService;
    }

    // Reads each product again, so that names and prices are always up to date
    public List<CartLine> getLines(Cart cart, Locale locale) {
        List<CartLine> lines = new ArrayList<>();

        for (Integer productId : cart.getQuantities().keySet()) {
            Product product = categoryAndProductService.getProduct(productId, locale);

            // Skip a product that was removed from the database
            if (product != null) {
                lines.add(new CartLine(product, cart.getQuantities().get(productId)));
            }
        }

        return lines;
    }

    public BigDecimal getTotal(List<CartLine> lines) {
        BigDecimal total = BigDecimal.ZERO;

        for (CartLine line : lines) {
            total = total.add(line.getTotal());
        }

        return total;
    }

    // The product exists and is in stock
    public boolean isAvailable(Integer productId, Locale locale) {
        Product product = categoryAndProductService.getProduct(productId, locale);

        return product != null && product.getInStock();
    }
}
