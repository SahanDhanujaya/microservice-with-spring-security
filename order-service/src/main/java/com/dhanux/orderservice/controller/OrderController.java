package com.dhanux.orderservice.controller;

import java.util.List;
import com.dhanux.orderservice.dto.OrderDto;
import com.dhanux.orderservice.exception.OrderException;
import com.dhanux.orderservice.model.Order;
import com.dhanux.orderservice.response.OrderResponse;
import com.dhanux.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 00:39
 * @ProjectDetails microservice-with-spring-security-1
 */

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final ModelMapper modelMapper;

    @PostMapping
    @PreAuthorize("hasRole(('CASHIER'))")
    public ResponseEntity<OrderResponse<OrderDto>> placedOrder (
            @RequestBody OrderDto orderDto
    )
    {
        Order createdOrder = null;
        try {
            createdOrder = orderService.placeOrder(modelMapper.map(orderDto, Order.class));
        } catch (OrderException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new OrderResponse<>(
                            "Failed to place order: " + e.getMessage(),
                            null,
                            HttpStatus.BAD_REQUEST
                    ));
        }
        OrderResponse<OrderDto> response = new OrderResponse<>(
                "Order placed successfully",
                modelMapper.map(createdOrder, OrderDto.class),
                HttpStatus.CREATED
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse<OrderDto>> getOrderById (
            @PathVariable String orderId
    )
    {
        Order fetchedOrder = null;
        try {
            fetchedOrder = orderService.getOrderById(orderId);
        } catch (OrderException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new OrderResponse<>(
                            "Order not found: " + e.getMessage(),
                            null,
                            HttpStatus.NOT_FOUND
                    ));
        }
        OrderResponse<OrderDto> response = new OrderResponse<>(
                "Order fetched successfully",
                modelMapper.map(fetchedOrder, OrderDto.class),
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<OrderResponse<List<OrderDto>>> getOrdersByBranchId (
            @PathVariable String branchId
    )
    {
        List<Order> orders = null;
        try {
            orders = orderService.getListOfOrdersByBranchId(branchId);
        } catch (OrderException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new OrderResponse<>(
                            "No orders found for branch: " + e.getMessage(),
                            null,
                            HttpStatus.NOT_FOUND
                    ));
        }
        List<OrderDto> orderDtos = orders.stream()
                .map(order -> modelMapper.map(order, OrderDto.class))
                .toList();
        OrderResponse<List<OrderDto>> response = new OrderResponse<>(
                "Orders fetched successfully",
                orderDtos,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<OrderResponse<List<OrderDto>>> getOrdersByUserId (
            @PathVariable String userId
    )
    {
        List<Order> orders = null;
        try {
            orders = orderService.getAllOrdersPlacedByUserId(userId);
        } catch (OrderException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new OrderResponse<>(
                            "No orders found for user: " + e.getMessage(),
                            null,
                            HttpStatus.NOT_FOUND
                    ));
        }
        List<OrderDto> orderDtos = orders.stream()
                .map(order -> modelMapper.map(order, OrderDto.class))
                .toList();
        OrderResponse<List<OrderDto>> response = new OrderResponse<>(
                "Orders fetched successfully",
                orderDtos,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/branch/{branchId}/today")
    public ResponseEntity<OrderResponse<List<OrderDto>>> getTodayOrdersByBranchId (
            @PathVariable String branchId
    )
    {
        List<Order> orders = null;
        try {
            orders = orderService.getTodayOrdersByBranchId(branchId);
        } catch (OrderException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new OrderResponse<>(
                            "No orders found for branch today: " + e.getMessage(),
                            null,
                            HttpStatus.NOT_FOUND
                    ));
        }
        List<OrderDto> orderDtos = orders.stream()
                .map(order -> modelMapper.map(order, OrderDto.class))
                .toList();
        OrderResponse<List<OrderDto>> response = new OrderResponse<>(
                "Today's orders fetched successfully",
                orderDtos,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<OrderResponse<List<OrderDto>>> getOrdersByCustomerId (
            @PathVariable String customerId
    )
    {
        List<Order> orders = null;
        try {
            orders = orderService.getOrdersByCustomerId(customerId);
        } catch (OrderException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new OrderResponse<>(
                            "No orders found for customer: " + e.getMessage(),
                            null,
                            HttpStatus.NOT_FOUND
                    ));
        }
        List<OrderDto> orderDtos = orders.stream()
                .map(order -> modelMapper.map(order, OrderDto.class))
                .toList();
        OrderResponse<List<OrderDto>> response = new OrderResponse<>(
                "Orders fetched successfully",
                orderDtos,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{orderId}")
    @PreAuthorize("hasRole(('CASHIER'))")
    public ResponseEntity<OrderResponse<Void>> deleteOrderById (
            @PathVariable String orderId
    )
    {
        try {
            orderService.deleteOrderById(orderId);
        } catch (OrderException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new OrderResponse<>(
                            "Order not found: " + e.getMessage(),
                            null,
                            HttpStatus.NOT_FOUND
                    ));
        }
        OrderResponse<Void> response = new OrderResponse<>(
                "Order deleted successfully",
                null,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }
}
