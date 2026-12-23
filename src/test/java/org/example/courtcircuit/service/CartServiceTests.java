// Written by claude opus 5.5 based on the DB and model
package org.example.courtcircuit.service;

import org.example.courtcircuit.model.Cart;
import org.example.courtcircuit.model.CartLine;
import org.example.courtcircuit.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CartServiceTests {
    @Mock
    private CategoryAndProductService categoryAndProductService;

    @InjectMocks
    private CartService cartService;

    private Product carrots;
    private Cart cart;

    @BeforeEach
    void setUp() {
        carrots = new Product();
        carrots.setUnitPrice(new BigDecimal("2.40"));
        cart = new Cart();
    }

    @Test
    void totalIsPriceTimesQuantity() {
        when(categoryAndProductService.getProduct(1, Locale.FRENCH)).thenReturn(carrots);
        cart.addProduct(1, 3);

        List<CartLine> lines = cartService.getLines(cart, Locale.FRENCH);

        assertEquals(new BigDecimal("7.20"), cartService.getTotal(lines));
    }

    @Test
    void onlyProductsInStockAreAvailable() {
        when(categoryAndProductService.getProduct(1, Locale.FRENCH)).thenReturn(carrots);

        carrots.setInStock(true);
        assertTrue(cartService.isAvailable(1, Locale.FRENCH));

        carrots.setInStock(false);
        assertFalse(cartService.isAvailable(1, Locale.FRENCH));
    }
}
