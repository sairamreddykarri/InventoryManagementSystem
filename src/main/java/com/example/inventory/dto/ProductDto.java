package com.example.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public class ProductDto {
    @NotBlank(message = "Product name is required")
    public String name;

    @NotBlank(message = "SKU is required")
    public String sku;

    public String category;

    @PositiveOrZero(message = "Quantity must be zero or positive")
    public Integer quantity;

    public String supplier;

    @NotNull(message = "Price is required")
    public BigDecimal price;

    public String location;

    // No-arg constructor for Jackson
    public ProductDto() {}
}
