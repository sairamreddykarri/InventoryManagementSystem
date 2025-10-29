package com.example.inventory.controller;

import com.example.inventory.dto.ProductDto;
import com.example.inventory.model.AuditLog;
import com.example.inventory.model.Product;
import com.example.inventory.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> list() { return productService.listAll(); }

    @PostMapping("/products")
    public ResponseEntity<?> add(@RequestBody @Valid ProductDto dto, Principal p) {
        Product created = productService.addProduct(dto, p == null ? "anonymous" : p.getName());
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/products/{id}")
    public Product update(@PathVariable Long id, @RequestBody ProductDto dto, Principal p) {
        return productService.updateProduct(id, dto, p == null ? "anonymous" : p.getName());
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, Principal p) {
        // basic confirmation via query param (client should confirm before calling)
        productService.deleteProduct(id, p == null ? "anonymous" : p.getName());
        return ResponseEntity.noContent().build();
    }

    // Simple reporting endpoint: total stock and total SKUs
    @GetMapping("/products/report/stock-summary")
    public ResponseEntity<?> stockSummary() {
        var totalSkus = productService.listAll().size();
        var totalQuantity = productService.listAll().stream().mapToInt(p -> p.getQuantity() == null ? 0 : p.getQuantity()).sum();
        return ResponseEntity.ok(java.util.Map.of("totalSkus", totalSkus, "totalQuantity", totalQuantity));
    }

    @GetMapping("/audit")
    public List<AuditLog> audit() { return productService.auditHistory(); }
}
