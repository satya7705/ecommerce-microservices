package com.ecommerce.cart.controller;
import com.ecommerce.cart.model.*;
import com.ecommerce.cart.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/cart") @RequiredArgsConstructor
public class CartController {
    private final CartService service;
    @GetMapping("/{userId}") public ResponseEntity<Cart> get(@PathVariable String userId){ return ResponseEntity.ok(service.getCart(userId)); }
    @PostMapping("/{userId}/items") public ResponseEntity<Cart> add(@PathVariable String userId, @RequestBody CartItem item){ return ResponseEntity.ok(service.addItem(userId,item)); }
    @DeleteMapping("/{userId}/items/{productId}") public ResponseEntity<Cart> remove(@PathVariable String userId, @PathVariable String productId){ return ResponseEntity.ok(service.removeItem(userId,productId)); }
    @DeleteMapping("/{userId}") public ResponseEntity<Void> clear(@PathVariable String userId){ service.clearCart(userId); return ResponseEntity.noContent().build(); }
    @GetMapping("/health") public ResponseEntity<String> health(){ return ResponseEntity.ok("Cart service running"); }
}
