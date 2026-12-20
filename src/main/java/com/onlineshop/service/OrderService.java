
package com.onlineshop.service;

import com.onlineshop.model.Order;
import com.onlineshop.model.OrderItem;
import com.onlineshop.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(int id) {
        return orderRepository.findById(id);
    }

    @Transactional
    public void createOrder(Order order) {

        if (order.getCustomer() == null ||
                order.getCustomer().getId() <= 0) {
            throw new IllegalArgumentException("Customer is required");
        }

        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one product"
            );
        }

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : order.getItems()) {
            if (item.getProduct() == null ||
                    item.getProduct().getId() <= 0) {
                throw new IllegalArgumentException("Invalid product");
            }

            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException(
                        "Quantity must be greater than zero"
                );
            }

            if (item.getPrice() == null ||
                    item.getPrice().signum() <= 0) {
                throw new IllegalArgumentException("Invalid product price");
            }

            total = total.add(
                    item.getPrice().multiply(
                            BigDecimal.valueOf(item.getQuantity())
                    )
            );
        }

        order.setTotalAmount(total);
        order.setStatus("NEW");
        order.setOrderDate(LocalDateTime.now());

        int orderId = orderRepository.save(order);

        orderRepository.saveOrderItems(orderId, order.getItems());
    }

    public void updateOrderStatus(int id, String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException(
                    "Order status cannot be empty"
            );
        }

        orderRepository.updateStatus(id, status);
    }

    public void deleteOrder(int id) {
        orderRepository.deleteById(id);
    }
}
