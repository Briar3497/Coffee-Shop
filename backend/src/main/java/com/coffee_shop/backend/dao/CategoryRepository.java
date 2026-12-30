package com.coffee_shop.backend.dao;

import com.coffee_shop.backend.Entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByCategoryType(String categoryName);
}