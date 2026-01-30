package com.ecommerce.controller;

import com.ecommerce.dto.RecommendationDTO;
import com.ecommerce.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Recommendation Controller - Handles HTTP requests for AI-powered product recommendations
 */
@RestController
@RequestMapping("/recommendations")
@CrossOrigin(origins = "*")
public class RecommendationController {
    
    @Autowired
    private RecommendationService recommendationService;
    
    /**
     * Get personalized recommendations for a user
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getRecommendedProducts(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "5") int limit) {
        try {
            List<RecommendationDTO> recommendations = recommendationService.getRecommendedProducts(userId, limit);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("userId", userId);
            response.put("count", recommendations.size());
            response.put("data", recommendations);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    /**
     * Get similar products
     */
    @GetMapping("/similar/{productId}")
    public ResponseEntity<Map<String, Object>> getSimilarProducts(
            @PathVariable Long productId,
            @RequestParam(defaultValue = "5") int limit) {
        try {
            List<RecommendationDTO> similarities = recommendationService.getSimilarProducts(productId, limit);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("productId", productId);
            response.put("count", similarities.size());
            response.put("data", similarities);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    /**
     * Get trending products
     */
    @GetMapping("/trending")
    public ResponseEntity<Map<String, Object>> getTrendingProducts(
            @RequestParam(defaultValue = "10") int limit) {
        List<RecommendationDTO> trending = recommendationService.getTrendingProducts(limit);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("count", trending.size());
        response.put("data", trending);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Track user behavior (for AI/ML model training)
     */
    @PostMapping("/track")
    public ResponseEntity<Map<String, Object>> trackUserBehavior(
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestParam String actionType) {
        try {
            recommendationService.trackUserBehavior(userId, productId, actionType);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "User behavior tracked successfully");
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
