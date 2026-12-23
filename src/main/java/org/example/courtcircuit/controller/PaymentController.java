package org.example.courtcircuit.controller;

import org.example.courtcircuit.model.Order;
import org.example.courtcircuit.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;

// Pages where PayPal sends the client back
@Controller
@RequestMapping("/payment")
public class PaymentController {
    private final OrderService orderService;

    @Autowired
    public PaymentController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}/success")
    public String success(@PathVariable("id") Integer id, Principal principal,
                          // Transaction id that PayPal adds to the address
                          @RequestParam(name = "tx", required = false) String transactionId) {
        Order order = orderService.payOrder(id, principal.getName(), transactionId);

        if (order == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        // PayPal did not confirm the payment
        if (!order.getPaymentStatus().equals(Order.PAID)) {
            return "redirect:/order/" + id + "?notPaid";
        }

        return "redirect:/order/" + id;
    }

    // The order stays PENDING: the client can try again
    @GetMapping("/{id}/cancel")
    public String cancel(@PathVariable("id") Integer id) {
        return "redirect:/order/" + id + "?cancelled";
    }
}
