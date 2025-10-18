package com.example.phone_shop.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class SimpleProductController {

    @GetMapping
    public List<Map<String, Object>> getAllProducts() {
        List<Map<String, Object>> products = new ArrayList<>();

        // iPhone 15 Pro
        Map<String, Object> product1 = new HashMap<>();
        product1.put("id", 1L);
        product1.put("name", "iPhone 15 Pro");
        product1.put("price", 999.99);
        product1.put("description", "Latest iPhone with titanium design and A17 Pro chip");
        product1.put("stock", 50);
        products.add(product1);

        // Samsung Galaxy S24
        Map<String, Object> product2 = new HashMap<>();
        product2.put("id", 2L);
        product2.put("name", "Samsung Galaxy S24");
        product2.put("price", 899.99);
        product2.put("description", "Premium Android smartphone with AI features");
        product2.put("stock", 30);
        products.add(product2);

        // Google Pixel 8
        Map<String, Object> product3 = new HashMap<>();
        product3.put("id", 3L);
        product3.put("name", "Google Pixel 8");
        product3.put("price", 699.99);
        product3.put("description", "AI-powered photography phone with Google Tensor G3");
        product3.put("stock", 25);
        products.add(product3);

        // OnePlus 12
        Map<String, Object> product4 = new HashMap<>();
        product4.put("id", 4L);
        product4.put("name", "OnePlus 12");
        product4.put("price", 799.99);
        product4.put("description", "Flagship killer with 100W fast charging");
        product4.put("stock", 20);
        products.add(product4);

        // Xiaomi 14
        Map<String, Object> product5 = new HashMap<>();
        product5.put("id", 5L);
        product5.put("name", "Xiaomi 14");
        product5.put("price", 599.99);
        product5.put("description", "High-performance budget flagship with Snapdragon 8 Gen 3");
        product5.put("stock", 40);
        products.add(product5);

        return products;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getProductById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        if (id == 1) {
            response.put("id", 1L);
            response.put("name", "iPhone 15 Pro");
            response.put("price", 999.99);
            response.put("description", "Latest iPhone with titanium design and A17 Pro chip");
            response.put("stock", 50);
            response.put("category", "Smartphone");
            response.put("brand", "Apple");
        } else if (id == 2) {
            response.put("id", 2L);
            response.put("name", "Samsung Galaxy S24");
            response.put("price", 899.99);
            response.put("description", "Premium Android smartphone with AI features");
            response.put("stock", 30);
            response.put("category", "Smartphone");
            response.put("brand", "Samsung");
        } else if (id == 3) {
            response.put("id", 3L);
            response.put("name", "Google Pixel 8");
            response.put("price", 699.99);
            response.put("description", "AI-powered photography phone with Google Tensor G3");
            response.put("stock", 25);
            response.put("category", "Smartphone");
            response.put("brand", "Google");
        } else if (id == 4) {
            response.put("id", 4L);
            response.put("name", "OnePlus 12");
            response.put("price", 799.99);
            response.put("description", "Flagship killer with 100W fast charging");
            response.put("stock", 20);
            response.put("category", "Smartphone");
            response.put("brand", "OnePlus");
        } else if (id == 5) {
            response.put("id", 5L);
            response.put("name", "Xiaomi 14");
            response.put("price", 599.99);
            response.put("description", "High-performance budget flagship with Snapdragon 8 Gen 3");
            response.put("stock", 40);
            response.put("category", "Smartphone");
            response.put("brand", "Xiaomi");
        } else {
            response.put("error", "Product not found");
            response.put("message", "Không tìm thấy sản phẩm với ID: " + id);
        }

        return response;
    }
}
