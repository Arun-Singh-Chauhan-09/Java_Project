package com.ecommerce.dao;

import com.ecommerce.entity.Order;
import com.ecommerce.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderDao {

    private final OrderRepository orderRepository;

    @Autowired
    public OrderDao(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    public Order findOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    public List<Order> findOrdersByUserId(Long userId) {
        return orderRepository.findOrdersByUserId(userId);
    }

    public void deleteOrderById(Long orderId) {
        orderRepository.deleteOrderById(orderId);
    }

    public void deleteOrderByUserId(Long userId) {
        orderRepository.deleteOrderByUserId(userId);
    }

}
