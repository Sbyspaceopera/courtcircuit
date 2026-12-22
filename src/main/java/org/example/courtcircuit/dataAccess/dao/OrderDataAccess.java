package org.example.courtcircuit.dataAccess.dao;

import org.example.courtcircuit.model.Order;

public interface OrderDataAccess {
    // Saves the order and all its lines, or nothing
    Order save(Order order);

    // Saves only the status, the reference and the date of the payment
    void updatePayment(Order order);

    // Returns null when the order does not exist
    Order findById(Integer id);
}
