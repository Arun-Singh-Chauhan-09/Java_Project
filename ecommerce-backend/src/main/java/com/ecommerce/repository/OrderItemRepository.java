package com.ecommerce.repository;

import com.ecommerce.entity.OrderItem;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    @Modifying
    @Transactional
    @Query("""
            DELETE FROM OrderItem oi
            WHERE oi.order.id = :orderId
            """)
    void deleteOrderItemByOrderId(@Param("orderId") Long orderId);

    @Query("""
           SELECT oi FROM OrderItem oi
           WHERE oi.order.id = :orderId
           """)
    List<OrderItem> findOrderItemsByOrderId(@Param("orderId") Long orderId);

    @Query("""
           SELECT oi FROM OrderItem oi
           WHERE oi.order.id = :orderId
           AND oi.order.user.id = :userId
           """)
    List<OrderItem> findOrderItemsByOrderIdAndUserId(@Param("orderId") Long orderId, @Param("userId") Long userId);

    @Query("""
           SELECT oi FROM OrderItem oi
           WHERE oi.order.user.id = :userId
           """)
    List<OrderItem> findOrderItemsByUserId(@Param("userId") Long userId);
}
