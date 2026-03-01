package com.foodapp.foodapp.service;

import com.foodapp.foodapp.model.*;
import com.foodapp.foodapp.repository.*;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    // Dependencies needed to fetch users, their current carts, and save orders
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;

    public OrderService(UserRepository userRepository,
                        CartRepository cartRepository,
                        OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.cartRepository = cartRepository;
        this.orderRepository = orderRepository;
    }

    public Order placeOrder(Long userId) {

        // 1. Fetch the user to verify they exist
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Fetch the user's cart
        Cart cart = cartRepository.findCartByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart is empty"));

        // 3. Prevent placing an order if the cart has no items
        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // 4. Initialize the new Order object
        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now()); // Timestamp the order exactly when it's placed

        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0;

        // 5. Transfer items from the Cart to the Order
        // This 'flattens' the cart data into a permanent order record
        for (CartItem cartItem : cart.getItems()) {

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order); // Link this item to the parent order
            orderItem.setFoodItem(cartItem.getFoodItem());
            orderItem.setQuantity(cartItem.getQuantity());

            // Calculate price based on current quantity
            double itemTotal = cartItem.getFoodItem().getPrice() * cartItem.getQuantity();
            orderItem.setPrice(itemTotal);

            total += itemTotal; // Running sum for the whole order

            orderItems.add(orderItem);
        }

        // 6. Finalize the order record
        order.setItems(orderItems);
        order.setTotalAmount(total);

        // 7. Save to DB (This persists the order and all OrderItems)
        Order savedOrder = orderRepository.save(order);

        // 8. Clean up: Empty the cart after successful order placement
        cart.getItems().clear();
        cartRepository.save(cart);

        return savedOrder;
    }

    // Retrieve order history for a specific user
    public List<Order> getUserOrders(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return orderRepository.findByUser(user);
    }

    // Admin function: Get everything
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}