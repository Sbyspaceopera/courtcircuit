package org.example.courtcircuit.controller;

import jakarta.validation.Valid;
import org.example.courtcircuit.model.Cart;
import org.example.courtcircuit.model.CartLine;
import org.example.courtcircuit.model.Order;
import org.example.courtcircuit.model.OrderForm;
import org.example.courtcircuit.service.CartService;
import org.example.courtcircuit.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.security.Principal;
import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/order")
@SessionAttributes({CartController.CART})
public class OrderController {
    private final CartService cartService;
    private final OrderService orderService;
    private final String sellerEmail;

    @Autowired
    public OrderController(CartService cartService, OrderService orderService,
                           @Value("${paypal.seller-email}") String sellerEmail) {
        this.cartService = cartService;
        this.orderService = orderService;
        this.sellerEmail = sellerEmail;
    }

    // Same session attribute as in CartController
    @ModelAttribute(CartController.CART)
    public Cart createCart() {
        return new Cart();
    }

    // Summary to confirm before the order is saved
    @GetMapping
    public String showOrder(@ModelAttribute(name = CartController.CART, binding = false) Cart cart,
                            Model model, Locale locale, Principal principal) {
        List<CartLine> lines = cartService.getLines(cart, locale);

        if (lines.isEmpty()) {
            return "redirect:/cart";
        }

        model.addAttribute("orderForm", orderService.createForm(principal.getName()));

        return showSummary(model, lines);
    }

    @PostMapping
    public String confirmOrder(@ModelAttribute(name = CartController.CART, binding = false) Cart cart,
                               @Valid @ModelAttribute("orderForm") OrderForm form,
                               BindingResult errors, Model model, Locale locale, Principal principal) {
        List<CartLine> lines = cartService.getLines(cart, locale);

        if (lines.isEmpty()) {
            return "redirect:/cart";
        }

        if (!orderService.allInStock(lines)) {
            return "redirect:/cart?error";
        }

        if (!errors.hasFieldErrors("localityId") && !orderService.localityExists(form.getLocalityId())) {
            errors.rejectValue("localityId", "UnknownLocality");
        }

        if (errors.hasErrors()) {
            return showSummary(model, lines);
        }

        Order order = orderService.placeOrder(principal.getName(), form, lines);

        cart.clear();

        return "redirect:/order/" + order.getId();
    }

    @GetMapping("/{id}")
    public String showSavedOrder(@PathVariable("id") Integer id, Model model, Principal principal) {
        Order order = orderService.getOrder(id, principal.getName());

        if (order == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        model.addAttribute("title", "order.details");
        model.addAttribute("order", order);
        model.addAttribute("sellerEmail", sellerEmail);
        // PayPal needs full addresses, e.g. http://localhost:8080/payment/4
        model.addAttribute("paymentUrl", ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/payment/" + id)
                .toUriString());

        return "order-details";
    }

    private String showSummary(Model model, List<CartLine> lines) {
        model.addAttribute("title", "order.title");
        model.addAttribute("lines", lines);
        model.addAttribute("total", cartService.getTotal(lines));
        model.addAttribute("localities", orderService.getLocalities());

        return "order";
    }
}
