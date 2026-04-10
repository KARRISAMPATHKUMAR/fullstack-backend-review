package com.heritageloom.repository;

import com.heritageloom.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Search products by name (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Filter by artisan
    List<Product> findByArtisanContainingIgnoreCase(String artisan);

    // Filter by region
    List<Product> findByRegionContainingIgnoreCase(String region);

    // Filter by weave type
    List<Product> findByWeaveContainingIgnoreCase(String weave);

    // Only in-stock items
    List<Product> findByStockGreaterThan(int quantity);
}
