package org.example.courtcircuit.controller;

import jakarta.validation.Valid;
import org.example.courtcircuit.model.Cart;
import org.example.courtcircuit.model.CartForm;
import org.example.courtcircuit.model.CartLine;
import org.example.courtcircuit.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/cart")
@SessionAttributes({CartController.CART})
public class CartController {
    public static final String CART = "cart";

    private final CartService cartService;

    @Autowired
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Creates the empty cart at the first visit
    @ModelAttribute(CART)
    public Cart createCart() {
        return new Cart();
    }

    @GetMapping
    public String showCart(@ModelAttribute(name = CART, binding = false) Cart cart,
                           Model model, Locale locale) {
        List<CartLine> lines = cartService.getLines(cart, locale);

        model.addAttribute("title", "nav.cart");
        model.addAttribute("lines", lines);
        model.addAttribute("total", cartService.getTotal(lines));

        return "cart";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute(name = CART, binding = false) Cart cart,
                      @Valid @ModelAttribute("cartForm") CartForm form,
                      BindingResult errors, Locale locale) {
        if (errors.hasFieldErrors("productId")) {
            return "redirect:/categories";
        }

        if (errors.hasErrors() || !cartService.isAvailable(form.getProductId(), locale)) {
            return "redirect:/product/" + form.getProductId() + "?error";
        }

        cart.addProduct(form.getProductId(), form.getQuantity());

        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute(name = CART, binding = false) Cart cart,
                         @Valid @ModelAttribute("cartForm") CartForm form,
                         BindingResult errors) {
        // Only a product that is already in the cart can be updated
        if (errors.hasErrors() || !cart.getQuantities().containsKey(form.getProductId())) {
            return "redirect:/cart?error";
        }

        cart.setQuantity(form.getProductId(), form.getQuantity());

        return "redirect:/cart";
    }

    @PostMapping("/remove")
    public String remove(@ModelAttribute(name = CART, binding = false) Cart cart,
                         @RequestParam("productId") Integer productId) {
        cart.removeProduct(productId);

        return "redirect:/cart";
    }
}