package com.gqt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gqt.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}