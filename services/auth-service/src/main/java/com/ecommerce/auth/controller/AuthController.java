package com.ecommerce.auth.controller;
import com.ecommerce.auth.dto.*;
import com.ecommerce.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") @RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register") public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest r){ return ResponseEntity.status(201).body(ApiResponse.success("Registered",authService.register(r))); }
    @PostMapping("/login") public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest r){ return ResponseEntity.ok(ApiResponse.success("Login successful",authService.login(r))); }
    @PostMapping("/refresh") public ResponseEntity<ApiResponse<AuthResponse>> refresh(@RequestHeader("Authorization") String h){
        if(h==null||!h.startsWith("Bearer ")) return ResponseEntity.badRequest().body(ApiResponse.error("Token required"));
        return ResponseEntity.ok(ApiResponse.success("Token refreshed",authService.refreshToken(h.substring(7))));
    }
    @GetMapping("/health") public ResponseEntity<String> health(){ return ResponseEntity.ok("Auth service running"); }
}
