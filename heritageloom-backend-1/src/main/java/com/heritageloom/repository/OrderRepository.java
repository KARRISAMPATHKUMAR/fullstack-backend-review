package com.heritageloom.repository;

import com.heritageloom.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Get all orders for a specific user (Buyer's order history)
    List<Order> findByUserId(Long userId);

    // Get all orders for a specific product (Admin/Artisan view)
    List<Order> findByProductId(Long productId);

    // Get orders by status
    List<Order> findByStatus(String status);
}
