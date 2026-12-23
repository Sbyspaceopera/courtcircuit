package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.ClientDataAccess;
import org.example.courtcircuit.dataAccess.dao.LocalityDataAccess;
import org.example.courtcircuit.dataAccess.dao.OrderDataAccess;
import org.example.courtcircuit.model.CartLine;
import org.example.courtcircuit.model.Client;
import org.example.courtcircuit.model.Order;
import org.example.courtcircuit.model.OrderForm;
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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTests {
    @Mock
    private ClientDataAccess clientDataAccess;

    @Mock
    private LocalityDataAccess localityDataAccess;

    @Mock
    private OrderDataAccess orderDataAccess;

    @Mock
    private PayPalService payPalService;

    @InjectMocks
    private OrderService orderService;

    private Client alice;
    private Product carrots;

    @BeforeEach
    void setUp() {
        alice = new Client();
        alice.setLogin("alice");

        carrots = new Product();
        carrots.setId(1);
        carrots.setName("Carottes");
        carrots.setUnitPrice(new BigDecimal("2.40"));
        carrots.setInStock(true);
    }

    @Test
    void placeOrderSavesPendingOrderWithCopiedNameAndPrice() {
        when(clientDataAccess.findByLogin("alice")).thenReturn(alice);

        orderService.placeOrder("alice", new OrderForm(), List.of(new CartLine(carrots, 3)));

        ArgumentCaptor<Order> saved = ArgumentCaptor.forClass(Order.class);
        verify(orderDataAccess).save(saved.capture());
        assertEquals(Order.PENDING, saved.getValue().getPaymentStatus());
        assertSame(alice, saved.getValue().getClient());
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
    void unknownOrderIsNull() {
        assertNull(orderService.getOrder(999, "alice"));
    }

    @Test
    void outOfStockProductBlocksTheOrder() {
        List<CartLine> lines = List.of(new CartLine(carrots, 1));

        assertTrue(orderService.allInStock(lines));

        carrots.setInStock(false);
        assertFalse(orderService.allInStock(lines));
    }

    @Test
    void confirmedPaymentSavesPayPalReferenceAndDate() {
        Order order = new Order();
        order.setClient(alice);
        order.setPaymentStatus(Order.PENDING);
        when(orderDataAccess.findById(1)).thenReturn(order);
        when(payPalService.isPaid("TX123", order.getTotal())).thenReturn(true);

        orderService.payOrder(1, "alice", "TX123");

        verify(orderDataAccess).updatePayment(order);
        assertEquals(Order.PAID, order.getPaymentStatus());
        assertEquals("TX123", order.getPaymentReference());
        assertNotNull(order.getPaymentDate());
    }

    @Test
    void paymentNotConfirmedByPayPalLeavesOrderPending() {
        Order order = new Order();
        order.setClient(alice);
        order.setPaymentStatus(Order.PENDING);
        when(orderDataAccess.findById(1)).thenReturn(order);
        when(payPalService.isPaid("FAKE", order.getTotal())).thenReturn(false);

        orderService.payOrder(1, "alice", "FAKE");

        verify(orderDataAccess, never()).updatePayment(any());
        assertEquals(Order.PENDING, order.getPaymentStatus());
    }

    @Test
    void cancelledOrderCannotBePaid() {
        Order order = new Order();
        order.setClient(alice);
        order.setPaymentStatus("CANCELLED");
        when(orderDataAccess.findById(1)).thenReturn(order);

        orderService.payOrder(1, "alice", "TX123");

        verify(orderDataAccess, never()).updatePayment(any());
    }

    @Test
    void clientCannotPayTheOrderOfSomeoneElse() {
        Order order = new Order();
        order.setClient(alice);
        order.setPaymentStatus(Order.PENDING);
        when(orderDataAccess.findById(1)).thenReturn(order);

        assertNull(orderService.payOrder(1, "benoit", "TX123"));
        verify(orderDataAccess, never()).updatePayment(any());
    }
}
