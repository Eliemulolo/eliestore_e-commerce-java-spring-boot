package org.example.eliestoree.repository;

import org.example.eliestoree.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {}