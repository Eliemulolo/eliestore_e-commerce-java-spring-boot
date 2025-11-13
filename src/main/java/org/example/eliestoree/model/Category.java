package org.example.eliestoree.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class Category {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    // Aggregation: category has many products (products can exist without category)
    @OneToMany(mappedBy = "category")
    private Set<Product> products;

    // getters/setters...
}