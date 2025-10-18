package com.example.phone_shop.controller;

import com.example.phone_shop.domain.User;
import com.example.phone_shop.dto.LoginRequest;
import com.example.phone_shop.service.SimpleLoginService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final SimpleLoginService loginService; // injected by Spring

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        log.info("Login attempt for username: {}", request.getUsername());

        boolean ok = loginService.authenticate(request.getUsername(), request.getPassword());
        Map<String, Object> res = new HashMap<>();

        if (ok) {
            User u = loginService.getCurrentUser();
            res.put("success", true);
            res.put("message", "Login successful");
            res.put("user", Map.of(
                    "id",        u.getId(),
                    "username",  u.getUsername(),
                    "email",     u.getEmail(),
                    // đổi theo User của bạn: getRole() hoặc getUserRole()...
                    "role",      (u.getRole() != null ? u.getRole().name() : null),
                    "createdAt", u.getCreatedAt()
            ));
            log.info("Login successful for user: {}", u.getUsername());
            return ResponseEntity.ok(res);
        } else {
            res.put("success", false);
            res.put("message", "Invalid username or password");
            log.warn("Login failed for username: {}", request.getUsername());
            return ResponseEntity.badRequest().body(res);
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout() {
        Map<String, Object> res = new HashMap<>();
        if (loginService.isLoggedIn()) {
            User u = loginService.getCurrentUser();
            loginService.logout();
            res.put("success", true);
            res.put("message", "Logout successful");
            log.info("Logout successful for user: {}", u.getUsername());
            return ResponseEntity.ok(res);
        }
        res.put("success", false);
        res.put("message", "No user is currently logged in");
        return ResponseEntity.badRequest().body(res);
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> me() {
        Map<String, Object> res = new HashMap<>();
        if (loginService.isLoggedIn()) {
            User u = loginService.getCurrentUser();
            res.put("success", true);
            res.put("user", Map.of(
                    "id",        u.getId(),
                    "username",  u.getUsername(),
                    "email",     u.getEmail(),
                    "role",      (u.getRole() != null ? u.getRole().name() : null),
                    "createdAt", u.getCreatedAt()
            ));
            return ResponseEntity.ok(res);
        }
        res.put("success", false);
        res.put("message", "No user is currently logged in");
        return ResponseEntity.badRequest().body(res);
    }

    @GetMapping("/admin")
    public ResponseEntity<Map<String, Object>> admin() {
        Map<String, Object> res = new HashMap<>();
        res.put("isLoggedIn", loginService.isLoggedIn());
        res.put("isAdmin", loginService.isAdmin());
        if (loginService.isLoggedIn()) {
            res.put("username", loginService.getCurrentUser().getUsername());
        }
        return ResponseEntity.ok(res);
    }
}
