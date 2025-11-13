package org.example.eliestoree.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double amount;
    private String method;
    private String status; // e.g., PENDING, COMPLETED
    private LocalDateTime paymentDate;

    @OneToOne
    @JoinColumn(name="order_id")
    private OrderEntity order;

    // getters/setters...
}