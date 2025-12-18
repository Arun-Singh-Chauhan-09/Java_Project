package com.ecommerce.service;

import com.ecommerce.dao.OrderDao;
import com.ecommerce.dto.order_item.OrderItemRequest;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final UserService userService;
    private final ProductService productService;
    private final OrderDao orderDao;
    private final OrderItemService orderItemService;

    public OrderService(UserService userService, ProductService productService, OrderDao orderDao, OrderItemService orderItemService) {
        this.userService = userService;
        this.productService = productService;
        this.orderDao = orderDao;
        this.orderItemService = orderItemService;
    }

    @Transactional
    public Order createOrder(Long userId, List<OrderItemRequest> items) {
        User user = userService.getUserById(userId);
        if (user == null) throw new RuntimeException("User not found");

        Order order = new Order();
        order.setUser(user);
        order.setStatus("PLACED");

        List<OrderItem> orderItemEntities = new ArrayList<>();
        double total = 0;

        for (OrderItemRequest req : items) {
            Product product = productService.getProductById(req.getProductId());
            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setPrice(req.getPrice());
            item.setQuantity(req.getQuantity());
            item.setOrder(order);
            orderItemEntities.add(item);

            total += req.getPrice() * req.getQuantity();
        }

        order.setItems(orderItemEntities);
        order.setTotalAmount(total);

        return orderDao.saveOrder(order);
    }

    @Transactional
    public Order updateOrder(Long orderId, List<OrderItemRequest> updatedOrderItems, String status) {
        // 1️⃣ Fetch existing order
        Order existingOrder = orderDao.findOrderById(orderId);
        if (existingOrder == null) {
            throw new RuntimeException("Order not found with id: " + orderId);
        }

        // 2️⃣ Update status if provided
        if (status != null && !status.isEmpty()) {
            existingOrder.setStatus(status);
        }

        // 3️⃣ Update order items if provided
        if (updatedOrderItems != null && !updatedOrderItems.isEmpty()) {

            // Remove existing items first
            orderItemService.deleteOrderItemByOrderId(orderId);
            existingOrder.getItems().clear();

            // Map request DTOs to entities
            List<OrderItem> newItems = new ArrayList<>();
            for (OrderItemRequest req : updatedOrderItems) {
                if (req.getProductId() == null) {
                    throw new RuntimeException("Product ID is required for order item");
                }

                Product product = productService.getProductById(req.getProductId());
                if (product == null) {
                    throw new RuntimeException("Product not found with id: " + req.getProductId());
                }

                OrderItem item = new OrderItem();
                item.setProduct(product);
                item.setPrice(req.getPrice());
                item.setQuantity(req.getQuantity());
                item.setOrder(existingOrder); // ✅ Important: set parent order
                newItems.add(item);
            }

            existingOrder.setItems(newItems);

            // Recalculate total
            double total = newItems.stream()
                    .mapToDouble(i -> i.getPrice() * i.getQuantity())
                    .sum();
            existingOrder.setTotalAmount(total);
        }

        // 4️⃣ Save the order (items cascade via OneToMany)
        return orderDao.saveOrder(existingOrder);
    }




    public Order getOrderById(Long orderId) {
        return orderDao.findOrderById(orderId);
    }

    public List<Order> getOrdersByUserId(Long userId) {
        return orderDao.findOrdersByUserId(userId);
    }

}
