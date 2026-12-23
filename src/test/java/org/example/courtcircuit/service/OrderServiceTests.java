// Written by claude opus 5.5 based on the DB and model
package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.ClientDataAccess;
import org.example.courtcircuit.dataAccess.dao.OrderDataAccess;
import org.example.courtcircuit.model.CartLine;
import org.example.courtcircuit.model.Client;
import org.example.courtcircuit.model.Order;
import org.example.courtcircuit.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTests {
    @Mock
    private ClientDataAccess clientDataAccess;

    @Mock
    private OrderDataAccess orderDataAccess;

    @InjectMocks
    private OrderService orderService;

    private Client alice;
    private Product carrots;

    @BeforeEach
    void setUp() {
        alice = new Client();
        alice.setLogin("alice");
        alice.setStreetName("Rue des Lilas");

        carrots = new Product();
        carrots.setId(1);
        carrots.setName("Carottes");
        carrots.setUnitPrice(new BigDecimal("2.40"));
    }

    @Test
    void placeOrderSavesPendingOrderWithCopiedNameAndPrice() {
        when(clientDataAccess.findByLogin("alice")).thenReturn(alice);

        orderService.placeOrder("alice", List.of(new CartLine(carrots, 3)));

        ArgumentCaptor<Order> saved = ArgumentCaptor.forClass(Order.class);
        verify(orderDataAccess).save(saved.capture());
        assertEquals(Order.PENDING, saved.getValue().getPaymentStatus());
        assertSame(alice, saved.getValue().getClient());
        assertEquals("Rue des Lilas", saved.getValue().getDeliveryStreetName());
        assertEquals("Carottes", saved.getValue().getLines().get(0).getName());
        assertEquals(new BigDecimal("7.20"), saved.getValue().getTotal());
    }

    @Test
    void clientCanOnlySeeOwnOrders() {
        Order order = new Order();
        order.setClient(alice);
        when(orderDataAccess.findById(1)).thenReturn(order);

        assertSame(order, orderService.getOrder(1, "alice"));
        assertNull(orderService.getOrder(1, "benoit"));
    }

    @Test
    void returnFromPayPalMarksOrderToVerify() {
        Order order = new Order();
        order.setClient(alice);
        order.setPaymentStatus(Order.PENDING);
        when(orderDataAccess.findById(1)).thenReturn(order);

        orderService.markToVerify(1, "alice");

        verify(orderDataAccess).updateStatus(order);
        assertEquals(Order.TO_VERIFY, order.getPaymentStatus());
    }

    @Test
    void cancelledOrderCannotBePaid() {
        Order order = new Order();
        order.setClient(alice);
        order.setPaymentStatus("CANCELLED");
        when(orderDataAccess.findById(1)).thenReturn(order);

        orderService.markToVerify(1, "alice");

        verify(orderDataAccess, never()).updateStatus(order);
        assertEquals("CANCELLED", order.getPaymentStatus());
    }

    @Test
    void clientCannotPayTheOrderOfSomeoneElse() {
        Order order = new Order();
        order.setClient(alice);
        order.setPaymentStatus(Order.PENDING);
        when(orderDataAccess.findById(1)).thenReturn(order);

        assertNull(orderService.markToVerify(1, "benoit"));
        verify(orderDataAccess, never()).updateStatus(order);
    }
}
