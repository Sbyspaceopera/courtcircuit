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
    void addingTheSameProductTwiceAddsQuantities() {
        cart.addProduct(1, 2);
        cart.addProduct(1, 1);

        assertEquals(3, cart.getQuantities().get(1));
    }

    @Test
    void quantityNeverGoesOverTheMaximum() {
        cart.addProduct(1, 99);
        cart.addProduct(1, 5);

        assertEquals(Cart.MAX_QUANTITY, cart.getQuantities().get(1));
    }

    @Test
    void totalIsPriceTimesQuantity() {
        when(categoryAndProductService.getProduct(1, Locale.FRENCH)).thenReturn(carrots);
        cart.addProduct(1, 3);

        List<CartLine> lines = cartService.getLines(cart, Locale.FRENCH);

        assertEquals(new BigDecimal("7.20"), cartService.getTotal(lines));
    }

    @Test
    void emptyCartCostsNothing() {
        assertEquals(BigDecimal.ZERO, cartService.getTotal(cartService.getLines(cart, Locale.FRENCH)));
    }

    @Test
    void unknownProductIsSkipped() {
        when(categoryAndProductService.getProduct(999, Locale.FRENCH)).thenReturn(null);
        cart.addProduct(999, 1);

        assertTrue(cartService.getLines(cart, Locale.FRENCH).isEmpty());
    }

    @Test
    void onlyProductsInStockAreAvailable() {
        when(categoryAndProductService.getProduct(1, Locale.FRENCH)).thenReturn(carrots);

        carrots.setInStock(true);
        assertTrue(cartService.isAvailable(1, Locale.FRENCH));

        carrots.setInStock(false);
        assertFalse(cartService.isAvailable(1, Locale.FRENCH));
    }

    @Test
    void unknownProductIsNotAvailable() {
        when(categoryAndProductService.getProduct(999, Locale.FRENCH)).thenReturn(null);

        assertFalse(cartService.isAvailable(999, Locale.FRENCH));
    }
}
