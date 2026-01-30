package com.ecommerce.repository;

import com.ecommerce.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Product Repository - Handles database operations for Product entity
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    List<Product> findByCategory(String category);
    
    List<Product> findByBrand(String brand);
    
    List<Product> findByIsAvailableTrue();
    
    Page<Product> findByIsAvailableTrue(Pageable pageable);
    
    @Query("SELECT p FROM Product p WHERE p.productName LIKE %:keyword% OR p.description LIKE %:keyword%")
    Page<Product> searchProducts(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT p FROM Product p ORDER BY p.recommendationScore DESC LIMIT :limit")
    List<Product> findTopRecommendedProducts(@Param("limit") int limit);
    
    @Query("SELECT p FROM Product p ORDER BY p.viewCount DESC")
    List<Product> findMostViewedProducts(Pageable pageable);
    
    @Query("SELECT p FROM Product p ORDER BY p.purchaseCount DESC")
    List<Product> findBestSellingProducts(Pageable pageable);
}
