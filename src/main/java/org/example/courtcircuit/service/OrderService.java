package org.example.courtcircuit.service;

import org.example.courtcircuit.dataAccess.dao.ClientDataAccess;
import org.example.courtcircuit.dataAccess.dao.OrderDataAccess;
import org.example.courtcircuit.model.CartLine;
import org.example.courtcircuit.model.Client;
import org.example.courtcircuit.model.Order;
import org.example.courtcircuit.model.OrderLine;
import org.example.courtcircuit.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class OrderService {
    private final ClientDataAccess clientDataAccess;
    private final OrderDataAccess orderDataAccess;

    @Autowired
    public OrderService(ClientDataAccess clientDataAccess, OrderDataAccess orderDataAccess) {
        this.clientDataAccess = clientDataAccess;
        this.orderDataAccess = orderDataAccess;
    }

    public Client getClient(String login) {
        return clientDataAccess.findByLogin(login);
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

    // Saves the order before it is paid, delivered to the address of the client
    public Order placeOrder(String login, List<CartLine> cartLines) {
        Client client = clientDataAccess.findByLogin(login);
        Order order = new Order();

        order.setCreationTime(OffsetDateTime.now());
        order.setPaymentStatus(Order.PENDING);
        order.setClient(client);
        order.setRecipientFirstName(client.getFirstName());
        order.setRecipientLastName(client.getLastName());
        order.setDeliveryStreetName(client.getStreetName());
        order.setDeliveryNumInStreet(client.getNumInStreet());
        order.setDeliveryBox(client.getBox());
        order.setDeliveryLocality(client.getLocality());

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

    // The return from PayPal can be faked: the seller checks the payment, then marks the order as paid.
    // Returns null when the order does not exist or belongs to someone else.
    public Order markToVerify(Integer id, String login) {
        Order order = getOrder(id, login);

        if (order != null && order.getPaymentStatus().equals(Order.PENDING)) {
            order.setPaymentStatus(Order.TO_VERIFY);
            orderDataAccess.updateStatus(order);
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
