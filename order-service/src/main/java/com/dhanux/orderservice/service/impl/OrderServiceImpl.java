package com.dhanux.orderservice.service.impl;

import com.dhanux.orderservice.exception.OrderException;
import com.dhanux.orderservice.model.Order;
import com.dhanux.orderservice.repository.OrderRepository;
import com.dhanux.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 00:22
 * @ProjectDetails microservice-with-spring-security-1
 */

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    public Order placeOrder(Order order) throws OrderException {
        if (order == null) {
            throw new OrderException("Order cannot be null");
        }
        order.setCreatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    @Override
    public Order getOrderById(String orderId) throws OrderException {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderException("Order not found with id: " + orderId));
    }

    @Override
    public List<Order> getListOfOrdersByBranchId(String branchId) throws OrderException {
        if (orderRepository.existsByBranchId(branchId)) {
            return orderRepository.findByBranchId(branchId);
        } else {
            throw new OrderException("No orders found for branch id: " + branchId);
        }
    }

    @Override
    public List<Order> getAllOrdersPlacedByUserId(String userId) throws OrderException {
        if (orderRepository.existsByUserId(userId)) {
            return orderRepository.findByUserId(userId);
        } else {
            throw new OrderException("No orders found for user id: " + userId);
        }
    }

    @Override
    public List<Order> getTodayOrdersByBranchId(String branchId) throws OrderException {
        LocalDateTime startOfDay = LocalDateTime.now().toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1).minusNanos(1);

        if (orderRepository.existsByBranchIdAndCreatedAtBetween(branchId, startOfDay, endOfDay)) {
            return orderRepository.findByBranchIdAndCreatedAtBetween(branchId, startOfDay, endOfDay);
        } else {
            throw new OrderException("No orders found for branch id: " + branchId + " today.");
        }
    }

    @Override
    public List<Order> getOrdersByCustomerId(String customerId) throws OrderException {
        if (orderRepository.existsByCustomerId(customerId)) {
            return orderRepository.findByCustomerId(customerId);
        } else {
            throw new OrderException("No orders found for customer id: " + customerId);
        }
    }

    @Override
    public void deleteOrderById(String orderId) throws OrderException {
        if (orderRepository.existsById(orderId)) {
            orderRepository.deleteById(orderId);
        } else {
            throw new OrderException("Order not found with id: " + orderId);
        }
    }
}
