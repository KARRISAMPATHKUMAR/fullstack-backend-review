package com.heritageloom.service;

import com.heritageloom.model.Product;
import com.heritageloom.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updated) {
        Product existing = getProductById(id);
        existing.setName(updated.getName());
        existing.setArtisan(updated.getArtisan());
        existing.setRegion(updated.getRegion());
        existing.setPrice(updated.getPrice());
        existing.setUsd(updated.getUsd());
        existing.setWeave(updated.getWeave());
        existing.setMaterial(updated.getMaterial());
        existing.setColor(updated.getColor());
        existing.setStock(updated.getStock());
        existing.setRating(updated.getRating());
        existing.setReviews(updated.getReviews());
        existing.setBadge(updated.getBadge());
        existing.setImg(updated.getImg());
        existing.setCertified(updated.getCertified());
        existing.setStory(updated.getStory());
        return productRepository.save(existing);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Product> getInStockProducts() {
        return productRepository.findByStockGreaterThan(0);
    }
}
