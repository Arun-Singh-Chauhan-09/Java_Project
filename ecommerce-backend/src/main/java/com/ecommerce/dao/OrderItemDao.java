package com.ecommerce.dao;

import com.ecommerce.entity.OrderItem;
import com.ecommerce.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderItemDao {

    private final OrderItemRepository orderItemRepository;

    @Autowired
    public OrderItemDao(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public List<OrderItem> saveOrderItems(List<OrderItem> orderItems) {
        return orderItemRepository.saveAll(orderItems);
    }

    public void deleteOrderItemByOrderId(Long orderId) {
        orderItemRepository.deleteOrderItemByOrderId(orderId);
    }

    public List<OrderItem> findOrderItemsByOrderId(Long orderId) {
        return orderItemRepository.findOrderItemsByOrderId(orderId);
    }

    public List<OrderItem> findOrderItemsByOrderIdAndUserId(Long orderId, Long userId) {
        return orderItemRepository.findOrderItemsByOrderIdAndUserId(orderId, userId);
    }

    public List<OrderItem> findOrderItemsByUserId(Long userId) {
        return orderItemRepository.findOrderItemsByUserId(userId);
    }

}
