package com.farmmarketplace.farm_produce_marketplace.repository;

import com.farmmarketplace.farm_produce_marketplace.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String q);
    Page<Product> findByNameContainingIgnoreCase(String q, Pageable pageable);
}


