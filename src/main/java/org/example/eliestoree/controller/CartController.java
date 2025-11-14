package org.example.eliestoree.controller;

import org.example.eliestoree.model.Customer;
import org.example.eliestoree.model.ShoppingCart;
import org.example.eliestoree.repository.CustomerRepository;
import org.example.eliestoree.service.CartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;
    private final CustomerRepository customerRepo; // naive: find the test customer
    public CartController(CartService cartService, CustomerRepository customerRepo) {
        this.cartService = cartService; this.customerRepo = customerRepo;
    }

    @GetMapping
    public String viewCart(Model model) {
        Customer c = customerRepo.findById(1L).orElseThrow(); // demo only
        ShoppingCart cart = cartService.getOrCreateCartForCustomer(c);
        model.addAttribute("cart", cart);
        return "cart/view";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId, @RequestParam int qty) {
        Customer c = customerRepo.findById(1L).orElseThrow(); // demo only
        ShoppingCart cart = cartService.getOrCreateCartForCustomer(c);
        cartService.addProduct(cart, productId, qty);
        return "redirect:/cart";
    }
}
