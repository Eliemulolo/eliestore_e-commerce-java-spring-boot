package org.example.eliestoree.model;

import jakarta.persistence.*;

@Entity
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private OrderEntity order;

    @ManyToOne
    private Product product;

    private int quantity;
    private double price;

    public double getSubtotal() {
        return price * quantity;
    }
    // getters/setters...
}