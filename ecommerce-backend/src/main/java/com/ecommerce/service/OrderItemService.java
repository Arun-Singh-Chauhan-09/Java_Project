package com.ecommerce.service;

import com.ecommerce.dao.OrderItemDao;
import com.ecommerce.entity.OrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemService {

    private final OrderItemDao orderItemDao;

    @Autowired
    public OrderItemService(OrderItemDao orderItemDao) {
        this.orderItemDao = orderItemDao;
    }

    public List<OrderItem> saveOrderItems(List<OrderItem> orderItems) {
        return orderItemDao.saveOrderItems(orderItems);
    }

    public void deleteOrderItemByOrderId(Long orderId) {
        orderItemDao.deleteOrderItemByOrderId(orderId);
    }

    public List<OrderItem> getOrderItemsByOrderId(Long orderId) {
        return orderItemDao.findOrderItemsByOrderId(orderId);
    }

    public List<OrderItem> getOrderItemsByOrderIdAndUserId(Long orderId, Long userId) {
        return orderItemDao.findOrderItemsByOrderIdAndUserId(orderId, userId);
    }

    public List<OrderItem> getOrderItemsByUserId(Long userId) {
        return orderItemDao.findOrderItemsByUserId(userId);
    }
}
