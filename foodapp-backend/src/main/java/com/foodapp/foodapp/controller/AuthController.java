package com.foodapp.foodapp.controller;

import com.foodapp.foodapp.model.User;
import com.foodapp.foodapp.security.JwtUtil;
import com.foodapp.foodapp.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService,
                          JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    // Register
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // Login
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String password = request.get("password");

        User user = userService.loginUser(email, password);

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("role", user.getRole().name());

        return response;
    }
}

/*
admin -> sai@gmail.com pass->1234
eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJzYWlAZ21haWwuY29tIiwicm9sZSI6IkFETUlOIiwiaWF0IjoxNzcyMzU4NzcxLCJleHAiOjE3NzIzNjIzNzF9.0urrR9XensNatzwD7rDaD4VWKeBF1_CQy0jl6QD2808*/
