package com.ecommerce.service;

import com.ecommerce.dto.RecommendationDTO;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.User;
import com.ecommerce.entity.UserBehavior;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserBehaviorRepository;
import com.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Recommendation Service - AI/ML-based product recommendation system
 * Uses collaborative filtering and user behavior analysis
 */
@Service
@Transactional
public class RecommendationService {
    
    @Autowired
    private UserBehaviorRepository userBehaviorRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * Track user behavior (view, purchase, add to cart, etc.)
     */
    public void trackUserBehavior(Long userId, Long productId, String actionType) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));
        
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with ID: " + productId));
        
        UserBehavior behavior = new UserBehavior();
        behavior.setUser(user);
        behavior.setProduct(product);
        behavior.setActionType(actionType);
        behavior.setWeightage(calculateWeightage(actionType));
        
        userBehaviorRepository.save(behavior);
    }
    
    /**
     * Get personalized product recommendations for a user
     * Uses collaborative filtering algorithm
     */
    public List<RecommendationDTO> getRecommendedProducts(Long userId, int limit) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));
        
        // Get user's behavior history
        List<UserBehavior> userBehaviors = userBehaviorRepository.findUserBehaviorByUserId(userId);
        
        if (userBehaviors.isEmpty()) {
            // If no behavior history, return top-rated products
            return getTopRatedProducts(limit);
        }
        
        // Get products the user has already interacted with
        Set<Long> viewedProductIds = userBehaviors.stream()
                .map(ub -> ub.getProduct().getProductId())
                .collect(Collectors.toSet());
        
        // Calculate recommendation scores for all products
        Map<Long, Double> recommendationScores = new HashMap<>();
        List<Product> allProducts = productRepository.findByIsAvailableTrue();
        
        for (Product product : allProducts) {
            if (!viewedProductIds.contains(product.getProductId())) {
                double score = calculateRecommendationScore(userId, product, userBehaviors);
                if (score > 0) {
                    recommendationScores.put(product.getProductId(), score);
                }
            }
        }
        
        // Sort by score and get top products
        return recommendationScores.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .limit(limit)
                .map(entry -> {
                    Product product = productRepository.findById(entry.getKey()).orElse(null);
                    if (product != null) {
                        RecommendationDTO dto = new RecommendationDTO();
                        dto.setProductId(product.getProductId());
                        dto.setProductName(product.getProductName());
                        dto.setPrice(product.getPrice());
                        dto.setCategory(product.getCategory());
                        dto.setRecommendationScore(entry.getValue());
                        dto.setReason("Based on your shopping interests");
                        return dto;
                    }
                    return null;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }
    
    /**
     * Get similar products based on category and rating
     */
    public List<RecommendationDTO> getSimilarProducts(Long productId, int limit) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with ID: " + productId));
        
        // Get products from same category with similar rating
        List<Product> similarProducts = productRepository.findByCategory(product.getCategory()).stream()
                .filter(p -> !p.getProductId().equals(productId) && p.getIsAvailable())
                .sorted((p1, p2) -> {
                    // Sort by similarity to original product
                    double diff1 = Math.abs(p1.getRating() - product.getRating());
                    double diff2 = Math.abs(p2.getRating() - product.getRating());
                    return Double.compare(diff1, diff2);
                })
                .limit(limit)
                .collect(Collectors.toList());
        
        return similarProducts.stream()
                .map(p -> {
                    RecommendationDTO dto = new RecommendationDTO();
                    dto.setProductId(p.getProductId());
                    dto.setProductName(p.getProductName());
                    dto.setPrice(p.getPrice());
                    dto.setCategory(p.getCategory());
                    dto.setRecommendationScore(p.getRating());
                    dto.setReason("Similar to '" + product.getProductName() + "'");
                    return dto;
                })
                .collect(Collectors.toList());
    }
    
    /**
     * Get trending products based on view count and purchase count
     */
    public List<RecommendationDTO> getTrendingProducts(int limit) {
        List<Product> trendingProducts = productRepository.findAll().stream()
                .filter(Product::getIsAvailable)
                .sorted((p1, p2) -> {
                    // Calculate trend score based on views and purchases
                    double score1 = (p1.getViewCount() * 0.3) + (p1.getPurchaseCount() * 0.7);
                    double score2 = (p2.getViewCount() * 0.3) + (p2.getPurchaseCount() * 0.7);
                    return Double.compare(score2, score1);
                })
                .limit(limit)
                .collect(Collectors.toList());
        
        return trendingProducts.stream()
                .map(p -> {
                    RecommendationDTO dto = new RecommendationDTO();
                    dto.setProductId(p.getProductId());
                    dto.setProductName(p.getProductName());
                    dto.setPrice(p.getPrice());
                    dto.setCategory(p.getCategory());
                    double trendScore = (p.getViewCount() * 0.3) + (p.getPurchaseCount() * 0.7);
                    dto.setRecommendationScore(trendScore);
                    dto.setReason("Trending now - Popular with other customers");
                    return dto;
                })
                .collect(Collectors.toList());
    }
    
    /**
     * Calculate recommendation score for a product
     * Based on user's past behavior and product characteristics
     */
    private double calculateRecommendationScore(Long userId, Product product, List<UserBehavior> userBehaviors) {
        double score = 0.0;
        
        // Factor 1: Category preference (30%)
        long categoryViews = userBehaviors.stream()
                .filter(ub -> product.getCategory().equals(ub.getProduct().getCategory()))
                .count();
        double categoryScore = (categoryViews / (double) userBehaviors.size()) * 30;
        
        // Factor 2: Product rating (20%)
        double ratingScore = (product.getRating() != null ? product.getRating() : 0) * 2;
        
        // Factor 3: Purchase frequency of similar products (30%)
        long purchaseInCategory = userBehaviors.stream()
                .filter(ub -> "PURCHASE".equals(ub.getActionType()) && 
                       product.getCategory().equals(ub.getProduct().getCategory()))
                .count();
        double purchaseScore = (purchaseInCategory / (double) userBehaviors.size()) * 30;
        
        // Factor 4: Product popularity (20%)
        double popularityScore = Math.min(product.getPurchaseCount() / 100.0, 20);
        
        score = categoryScore + ratingScore + purchaseScore + popularityScore;
        
        return score;
    }
    
    /**
     * Calculate weightage based on action type
     */
    private Double calculateWeightage(String actionType) {
        return switch (actionType.toUpperCase()) {
            case "VIEW" -> 1.0;
            case "ADD_TO_CART" -> 2.0;
            case "PURCHASE" -> 5.0;
            case "REVIEW" -> 3.0;
            case "WISHLIST" -> 2.5;
            default -> 1.0;
        };
    }
    
    /**
     * Get top-rated products
     */
    private List<RecommendationDTO> getTopRatedProducts(int limit) {
        List<Product> topProducts = productRepository.findByIsAvailableTrue().stream()
                .filter(p -> p.getRating() != null && p.getRating() > 0)
                .sorted((p1, p2) -> Double.compare(p2.getRating(), p1.getRating()))
                .limit(limit)
                .collect(Collectors.toList());
        
        return topProducts.stream()
                .map(p -> {
                    RecommendationDTO dto = new RecommendationDTO();
                    dto.setProductId(p.getProductId());
                    dto.setProductName(p.getProductName());
                    dto.setPrice(p.getPrice());
                    dto.setCategory(p.getCategory());
                    dto.setRecommendationScore(p.getRating());
                    dto.setReason("Top-rated product");
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
