package com.foodapp.foodapp.service;

import com.foodapp.foodapp.model.Cart;
import com.foodapp.foodapp.model.CartItem;
import com.foodapp.foodapp.model.FoodItem;
import com.foodapp.foodapp.model.User;
import com.foodapp.foodapp.repository.CartItemRepository;
import com.foodapp.foodapp.repository.CartRepository;
import com.foodapp.foodapp.repository.FoodRepository;
import com.foodapp.foodapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final FoodRepository foodRepository;

    public CartService(CartRepository cartRepository, CartItemRepository cartItemRepository, UserRepository userRepository, FoodRepository foodRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
        this.foodRepository = foodRepository;
    }

    public Cart addToCart(Long userId, Long foodId, Integer quantity) {
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("user not found"));

        FoodItem food = foodRepository.findById(foodId)
                .orElseThrow(()-> new RuntimeException("food not found"));

        Cart cart = cartRepository.findCartByUser(user)
                .orElseGet(()->{
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    newCart.setItems(new ArrayList<>());
                    return cartRepository.save(newCart);
                });

        //check if food already in cart
        for(CartItem item : cart.getItems()) {
            if(item.getFoodItem().getId().equals(foodId)) {
                item.setQuantity(item.getQuantity() + quantity);
                return cartRepository.save(cart);
            }
        }

        //add new item
        CartItem cartItem = new CartItem();
        cartItem.setCart(cart);
        cartItem.setFoodItem(food);
        cartItem.setQuantity(quantity);

        cart.getItems().add(cartItem);
        return cartRepository.save(cart);
    }

    public Cart getCart(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("user not found"));

        return cartRepository.findCartByUser(user)
                .orElseThrow(()-> new RuntimeException("Cart is Empty"));
    }

    public void removeFromCart(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }
}
