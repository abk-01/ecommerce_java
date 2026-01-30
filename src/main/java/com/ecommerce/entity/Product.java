package com.ecommerce.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Product Entity - Represents a product in the e-commerce system
 */
@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    
    @Column(nullable = false)
    private String productName;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(nullable = false)
    private Double price;
    
    @Column(nullable = false)
    private Integer quantity;
    
    @Column
    private String category;
    
    @Column
    private String brand;
    
    @Column
    private Double rating;
    
    @Column(columnDefinition = "BIGINT DEFAULT 0")
    private Long viewCount;
    
    @Column(columnDefinition = "BIGINT DEFAULT 0")
    private Long purchaseCount;
    
    @Column(columnDefinition = "DOUBLE DEFAULT 0.0")
    private Double recommendationScore;
    
    @Column(columnDefinition = "BOOLEAN DEFAULT true")
    private Boolean isAvailable;
    
    @Column(name = "created_at", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        isAvailable = true;
        viewCount = 0L;
        purchaseCount = 0L;
        recommendationScore = 0.0;
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
