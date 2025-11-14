package org.example.eliestoree.repository;

import org.example.eliestoree.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {}