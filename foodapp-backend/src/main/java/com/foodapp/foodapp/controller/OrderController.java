package com.foodapp.foodapp.controller;

import com.foodapp.foodapp.model.Order;
import com.foodapp.foodapp.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/place/{userId}")
    public Order placeOrder(@PathVariable("userId") Long userId) {
        return orderService.placeOrder(userId);
    }

    @GetMapping("/user/{userId}")
    public List<Order> findByUser(@PathVariable("userId") Long userId) {
        return orderService.getUserOrders(userId);
    }

    @GetMapping
    public List<Order> findAll() {
        return orderService.getAllOrders();
    }
}
