package com.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Product DTO - Data Transfer Object for Product entity
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Long productId;
    private String productName;
    private String description;
    private Double price;
    private Integer quantity;
    private String category;
    private String brand;
    private Double rating;
    private Long viewCount;
    private Long purchaseCount;
    private Double recommendationScore;
    private Boolean isAvailable;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
