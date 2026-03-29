package com.gqt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gqt.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}