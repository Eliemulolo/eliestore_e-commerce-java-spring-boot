package org.example.eliestoree.model;


import jakarta.persistence.*;
import java.util.List;

@Entity
public class ShoppingCart {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // aggregation: customer has cart (weak)
    @OneToOne
    private Customer customer;

    // composition: cart owns cart items, cascade remove
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items;

    public double getTotal() {
        return items == null ? 0.0 : items.stream().mapToDouble(CartItem::getSubtotal).sum();
    }

    // getters/setters...
}