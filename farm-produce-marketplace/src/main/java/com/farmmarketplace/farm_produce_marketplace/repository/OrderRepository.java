package com.farmmarketplace.farm_produce_marketplace.repository;

import com.farmmarketplace.farm_produce_marketplace.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}


