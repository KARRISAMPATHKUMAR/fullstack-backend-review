package com.heritageloom.controller;

import com.heritageloom.dto.ApiResponse;
import com.heritageloom.model.Product;
import com.heritageloom.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")   // 🔥 BASE URL
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final ProductService productService;

    // ✅ GET ALL PRODUCTS
    // http://localhost:8080/api/products
    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getAllProducts(
            @RequestParam(required = false) String search) {

        List<Product> products = (search != null && !search.isBlank())
                ? productService.searchByName(search)
                : productService.getAllProducts();

        return ResponseEntity.ok(ApiResponse.ok(products));
    }

    // ✅ GET PRODUCT BY ID
    // http://localhost:8080/api/products/1
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProduct(@PathVariable Long id) {
        try {
            Product product = productService.getProductById(id);
            return ResponseEntity.ok(ApiResponse.ok(product));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ GET IN-STOCK PRODUCTS
    // http://localhost:8080/api/products/in-stock
    @GetMapping("/in-stock")
    public ResponseEntity<ApiResponse<List<Product>>> getInStockProducts() {
        return ResponseEntity.ok(
                ApiResponse.ok(productService.getInStockProducts())
        );
    }

    // ✅ CREATE PRODUCT
    @PostMapping
    public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody Product product) {
        try {
            Product created = productService.createProduct(product);
            return ResponseEntity.ok(
                    ApiResponse.ok("Product created successfully", created)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // ✅ UPDATE PRODUCT
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {

        try {
            Product updated = productService.updateProduct(id, product);
            return ResponseEntity.ok(
                    ApiResponse.ok("Product updated successfully", updated)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // ✅ DELETE PRODUCT
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.ok(
                    ApiResponse.ok("Product deleted successfully", null)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}