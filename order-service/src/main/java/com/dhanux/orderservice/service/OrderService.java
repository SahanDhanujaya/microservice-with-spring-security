package com.dhanux.orderservice.service;

import java.util.List;
import com.dhanux.orderservice.exception.OrderException;
import com.dhanux.orderservice.model.Order;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 00:22
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface OrderService {
    Order placeOrder(Order order) throws OrderException;
    Order getOrderById(String orderId) throws OrderException;
    List<Order> getListOfOrdersByBranchId(String branchId) throws OrderException;
    List<Order> getAllOrdersPlacedByUserId(String userId) throws OrderException;
    List<Order> getTodayOrdersByBranchId(String branchId) throws OrderException;
    List<Order> getOrdersByCustomerId(String customerId) throws OrderException;
    void deleteOrderById(String orderId) throws OrderException;
}
