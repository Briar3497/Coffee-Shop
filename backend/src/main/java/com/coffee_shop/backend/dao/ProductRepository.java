package com.coffee_shop.backend.dao;

import com.coffee_shop.backend.Entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;


public interface ProductRepository extends JpaRepository<Product, Long> {

    Page<Product> findByCategory_CategoryId(
            Long categoryId,
            Pageable pageable
    );
}
