package com.example.security2.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    // Xử lý khi người dùng vào thẳng localhost:8080/
    @GetMapping("/")
    public String index(Authentication authentication) {
        return "Chào mừng " + authentication.getName() + " đến với trang chủ mặc định!";
    }

    // Endpoint /home như cũ
    @GetMapping("/home")
    public String home(Authentication authentication) {
        String username = authentication.getName();
        return "Hello, " + username;
    }
}