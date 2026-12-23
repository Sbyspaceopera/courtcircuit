package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.ClientDataAccess;
import org.example.courtcircuit.dataAccess.dao.LocalityDataAccess;
import org.example.courtcircuit.dataAccess.dao.OrderDataAccess;
import org.example.courtcircuit.model.CartLine;
import org.example.courtcircuit.model.Client;
import org.example.courtcircuit.model.Locality;
import org.example.courtcircuit.model.Order;
import org.example.courtcircuit.model.OrderForm;
import org.example.courtcircuit.model.OrderLine;
import org.example.courtcircuit.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class OrderService {
    private final ClientDataAccess clientDataAccess;
    private final LocalityDataAccess localityDataAccess;
    private final OrderDataAccess orderDataAccess;
    private final PayPalService payPalService;

    @Autowired
    public OrderService(ClientDataAccess clientDataAccess, LocalityDataAccess localityDataAccess,
                        OrderDataAccess orderDataAccess, PayPalService payPalService) {
        this.clientDataAccess = clientDataAccess;
        this.localityDataAccess = localityDataAccess;
        this.orderDataAccess = orderDataAccess;
        this.payPalService = payPalService;
    }

    public List<Locality> getLocalities() {
        return localityDataAccess.getLocalities();
    }

    // Delivery form filled with the address of the client
    public OrderForm createForm(String login) {
        Client client = clientDataAccess.findByLogin(login);
        OrderForm form = new OrderForm();

        form.setRecipientFirstName(client.getFirstName());
        form.setRecipientLastName(client.getLastName());
        form.setStreetName(client.getStreetName());
        form.setNumInStreet(client.getNumInStreet());
        form.setBox(client.getBox());
        form.setLocalityId(client.getLocality().getId());

        return form;
    }

    public boolean localityExists(Integer localityId) {
        return localityDataAccess.findById(localityId) != null;
    }

    // A product can run out of stock while it is in the cart
    public boolean allInStock(List<CartLine> lines) {
        for (CartLine line : lines) {
            if (!line.getProduct().getInStock()) {
                return false;
            }
        }

        return true;
    }

    // Saves the order before it is paid
    public Order placeOrder(String login, OrderForm form, List<CartLine> cartLines) {
        Order order = new Order();

        order.setCreationTime(OffsetDateTime.now());
        order.setPaymentStatus(Order.PENDING);
        order.setClient(clientDataAccess.findByLogin(login));
        order.setRecipientFirstName(form.getRecipientFirstName());
        order.setRecipientLastName(form.getRecipientLastName());
        order.setDeliveryStreetName(form.getStreetName());
        order.setDeliveryNumInStreet(form.getNumInStreet());
        order.setDeliveryBox(form.getBox() == null || form.getBox().isBlank() ? null : form.getBox());
        order.setDeliveryLocality(localityDataAccess.findById(form.getLocalityId()));

        for (CartLine cartLine : cartLines) {
            order.getLines().add(createLine(cartLine));
        }

        return orderDataAccess.save(order);
    }

    // Returns null when the order does not exist or belongs to someone else
    public Order getOrder(Integer id, String login) {
        Order order = orderDataAccess.findById(id);

        if (order == null || !order.getClient().getLogin().equals(login)) {
            return null;
        }

        return order;
    }

    // Returns null when the order does not exist or belongs to someone else.
    // The order stays pending unless PayPal confirms the transaction.
    public Order payOrder(Integer id, String login, String transactionId) {
        Order order = getOrder(id, login);

        // Only a pending order can be paid
        if (order != null && order.getPaymentStatus().equals(Order.PENDING)
                && payPalService.isPaid(transactionId, order.getTotal())) {
            order.setPaymentStatus(Order.PAID);
            order.setPaymentReference(transactionId);
            order.setPaymentDate(OffsetDateTime.now());
            orderDataAccess.updatePayment(order);
        }

        return order;
    }

    private OrderLine createLine(CartLine cartLine) {
        Product product = cartLine.getProduct();
        OrderLine line = new OrderLine();

        line.setProductId(product.getId());
        line.setName(product.getName());
        line.setUnitPrice(product.getUnitPrice());
        line.setQuantity(cartLine.getQuantity());

        return line;
    }
}
