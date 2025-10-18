package com.example.phone_shop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "forward:/index.html";
    }

    @GetMapping("/api")
    @ResponseBody
    public Map<String, Object> api() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Phone Shop E-commerce Application");
        response.put("status", "running");
        response.put("version", "1.0.0");
        response.put("description", "Ứng dụng e-commerce bán điện thoại với Spring Boot");
        response.put("technology", "Java 17, Spring Boot 3.2.0, Bootstrap 5");
        response.put("endpoints", Map.of(
                "home", "/",
                "products", "/products",
                "login", "/auth/login",
                "test", "/test",
                "api", "/api"));
        response.put("features", java.util.List.of(
                "REST API",
                "Responsive Design",
                "User Authentication",
                "Product Management"));
        return response;
    }

    @GetMapping("/test")
    @ResponseBody
    public Map<String, Object> test() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Test endpoint working!");
        response.put("status", "success");
        response.put("timestamp", System.currentTimeMillis());
        response.put("serverTime", java.time.LocalDateTime.now().toString());
        response.put("javaVersion", System.getProperty("java.version"));
        response.put("springBootVersion", "3.2.0");
        return response;
    }
}
