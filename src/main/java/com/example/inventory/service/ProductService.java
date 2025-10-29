package com.example.inventory.service;

import com.example.inventory.dto.ProductDto;
import com.example.inventory.model.AuditLog;
import com.example.inventory.model.Product;
import com.example.inventory.repository.AuditLogRepository;
import com.example.inventory.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final AuditLogRepository auditLogRepository;

    public ProductService(ProductRepository productRepository, AuditLogRepository auditLogRepository) {
        this.productRepository = productRepository;
        this.auditLogRepository = auditLogRepository;
    }

    @Transactional
    public Product addProduct(ProductDto dto, String username) {
        if (dto.sku == null || dto.sku.isBlank()) throw new DataIntegrityViolationException("SKU required");
        if (productRepository.existsBySku(dto.sku)) throw new DataIntegrityViolationException("SKU already exists");

        Product p = new Product();
        p.setName(dto.name);
        p.setSku(dto.sku);
        p.setCategory(dto.category);
        p.setQuantity(dto.quantity == null ? 0 : dto.quantity);
        p.setSupplier(dto.supplier);
        p.setPrice(dto.price);
        p.setLocation(dto.location);
        p.setCreatedAt(java.time.Instant.now());
        p.setUpdatedAt(java.time.Instant.now());
        Product saved = productRepository.save(p);

        recordAudit(saved, "ADD", "Created product", username);
        return saved;
    }

    @Transactional
    public Product updateProduct(Long id, ProductDto dto, String username) {
        Product p = productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Product not found"));
        StringBuilder sb = new StringBuilder();
        if (dto.name != null) { sb.append("name:").append(p.getName()).append("->").append(dto.name).append("; "); p.setName(dto.name); }
        if (dto.sku != null && !dto.sku.equals(p.getSku())) {
            if (productRepository.existsBySku(dto.sku)) throw new DataIntegrityViolationException("SKU already exists");
            sb.append("sku:").append(p.getSku()).append("->").append(dto.sku).append("; "); p.setSku(dto.sku);
        }
        if (dto.category != null) { sb.append("category:").append(p.getCategory()).append("->").append(dto.category).append("; "); p.setCategory(dto.category); }
        if (dto.quantity != null) { sb.append("quantity:").append(p.getQuantity()).append("->").append(dto.quantity).append("; "); p.setQuantity(dto.quantity); }
        if (dto.supplier != null) { sb.append("supplier:").append(p.getSupplier()).append("->").append(dto.supplier).append("; "); p.setSupplier(dto.supplier); }
        if (dto.price != null) { sb.append("price:").append(p.getPrice()).append("->").append(dto.price).append("; "); p.setPrice(dto.price); }
        if (dto.location != null) { sb.append("location:").append(p.getLocation()).append("->").append(dto.location).append("; "); p.setLocation(dto.location); }
        p.setUpdatedAt(java.time.Instant.now());
        Product saved = productRepository.save(p);
        recordAudit(saved, "UPDATE", sb.toString(), username);
        return saved;
    }

    @Transactional
    public void deleteProduct(Long id, String username) {
        Product p = productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Product not found"));
        productRepository.delete(p);
        recordAudit(p, "DELETE", "Deleted product", username);
    }

    public List<Product> listAll() { return productRepository.findAll(); }

    public Optional<Product> findById(Long id) { return productRepository.findById(id); }

    public List<AuditLog> auditHistory() { return auditLogRepository.findAll(); }

    private void recordAudit(Product p, String action, String details, String username) {
        AuditLog a = new AuditLog();
        a.setProductId(p.getId());
        a.setSku(p.getSku());
        a.setAction(action);
        a.setDetails(details == null ? "" : details);
        a.setPerformedBy(username == null ? "system" : username);
        a.setTimestamp(java.time.Instant.now());
        auditLogRepository.save(a);
    }
}
