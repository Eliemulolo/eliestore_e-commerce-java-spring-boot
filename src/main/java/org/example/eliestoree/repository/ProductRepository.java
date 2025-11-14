package org.example.eliestoree.repository;


import org.example.eliestoree.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}