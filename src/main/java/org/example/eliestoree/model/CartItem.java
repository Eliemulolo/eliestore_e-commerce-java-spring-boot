package org.example.eliestoree.model;

import jakarta.persistence.*;

@Entity
public class CartItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    private int quantity;

    @ManyToOne
    private ShoppingCart cart;

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    // getters/setters...
}