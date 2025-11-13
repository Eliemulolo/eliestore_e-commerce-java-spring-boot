package org.example.eliestoree.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Invoice {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime invoiceDate;
    private String billingAddress;

    @OneToOne
    @JoinColumn(name="order_id")
    private OrderEntity order;

    // generatePDF() would be a service method in real app
    // getters/setters...
}
