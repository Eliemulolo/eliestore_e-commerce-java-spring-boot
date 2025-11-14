package org.example.eliestoree.controller;



import org.example.eliestoree.model.OrderEntity;
import org.example.eliestoree.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    // Constructor Injection
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Show all orders
    @GetMapping
    public String listOrders(Model model) {
        List<OrderEntity> orders = orderService.getAllOrders();
        model.addAttribute("orders", orders);
        return "orders/list";  // → templates/orders/list.html
    }

    // Show a single order by ID
    @GetMapping("/{id}")
    public String viewOrder(@PathVariable Long id, Model model) {
        OrderEntity order = orderService.getOrderById(id);
        model.addAttribute("order", order);
        return "orders/view";  // → templates/orders/view.html
    }

    // Create a new order (via form)
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("order", new OrderEntity());
        return "orders/create";  // → templates/orders/create.html
    }

    // Handle form submission for creating/updating
    @PostMapping
    public String saveOrder(@ModelAttribute OrderEntity order) {
        orderService.saveOrder(order);
        return "redirect:/orders";
    }

    // Delete an order
    @GetMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return "redirect:/orders";
    }
}

