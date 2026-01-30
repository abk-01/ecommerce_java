package com.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Recommendation DTO - For product recommendations
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationDTO {
    private Long productId;
    private String productName;
    private Double price;
    private String category;
    private Double recommendationScore;
    private String reason;
}
