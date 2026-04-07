package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> user) {

        if (user.get("username").equals("admin") && user.get("password").equals("admin")) {
            return Map.of("token", "my-token-123");
        }

        throw new RuntimeException("Invalid login");
    }
}