package org.example.eliestoree.service;
import java.util.ArrayList;
import java.util.List;
import jakarta.transaction.Transactional;
import org.example.eliestoree.model.CartItem;
import org.example.eliestoree.model.OrderEntity;
import org.example.eliestoree.model.OrderItem;
import org.example.eliestoree.model.ShoppingCart;
import org.example.eliestoree.repository.OrderItemRepository;
import org.example.eliestoree.repository.OrderRepository;
import org.example.eliestoree.repository.ShoppingCartRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Transactional
public class OrderService {
    private final OrderRepository orderRepo;
    private final OrderItemRepository orderItemRepo;
    private final ShoppingCartRepository cartRepo;
    public OrderService(OrderRepository orderRepo, OrderItemRepository orderItemRepo, ShoppingCartRepository cartRepo) {
        this.orderRepo = orderRepo; this.orderItemRepo = orderItemRepo; this.cartRepo = cartRepo;
    }

    public OrderEntity createOrderFromCart(ShoppingCart cart) {
        OrderEntity order = new OrderEntity();
        order.setOrderDate(LocalDateTime.now());
        order.setCustomer(cart.getCustomer());
        order.setStatus("CREATED");

        List<OrderItem> items = new ArrayList<>();
        double total = 0;
        for (CartItem ci : cart.getItems()) {
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProduct(ci.getProduct());
            oi.setPrice(ci.getProduct().getPrice());
            oi.setQuantity(ci.getQuantity());
            total += oi.getSubtotal();
            items.add(oi);
        }
        order.setItems(items);
        order.setTotalAmount(total);

        cart.getItems().clear(); // empty cart (composition)
        cartRepo.save(cart);

        return orderRepo.save(order);
    }

    public List<OrderEntity> getAllOrders() {
        return List.of();
    }

    public OrderEntity getOrderById(Long id) {
        return null;
    }

    public void saveOrder(OrderEntity order) {
    }

    public void deleteOrder(Long id) {
    }
}

