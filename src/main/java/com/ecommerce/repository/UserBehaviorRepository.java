package com.ecommerce.repository;

import com.ecommerce.entity.UserBehavior;
import com.ecommerce.entity.User;
import com.ecommerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * UserBehavior Repository - Handles database operations for UserBehavior entity
 */
@Repository
public interface UserBehaviorRepository extends JpaRepository<UserBehavior, Long> {
    
    List<UserBehavior> findByUser(User user);
    
    List<UserBehavior> findByProduct(Product product);
    
    List<UserBehavior> findByActionType(String actionType);
    
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.user.userId = :userId ORDER BY ub.createdAt DESC")
    List<UserBehavior> findUserBehaviorByUserId(@Param("userId") Long userId);
    
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.user.userId = :userId AND ub.actionType = :actionType")
    List<UserBehavior> findUserBehaviorByUserIdAndActionType(@Param("userId") Long userId, @Param("actionType") String actionType);
    
    @Query("SELECT COUNT(DISTINCT ub.product.productId) FROM UserBehavior ub WHERE ub.user.userId = :userId")
    Long countDistinctProductsViewedByUser(@Param("userId") Long userId);
}
