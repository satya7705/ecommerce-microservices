package com.ecommerce.order.controller;
import com.ecommerce.order.entity.*;
import com.ecommerce.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/orders") @RequiredArgsConstructor
public class OrderController {
    private final OrderService service;
    @PostMapping public ResponseEntity<Order> create(@RequestBody Order o){ return ResponseEntity.status(201).body(service.create(o)); }
    @GetMapping("/user/{userId}") public ResponseEntity<List<Order>> byUser(@PathVariable String userId){ return ResponseEntity.ok(service.getByUser(userId)); }
    @GetMapping("/{id}") public ResponseEntity<Order> getById(@PathVariable Long id){ return ResponseEntity.ok(service.getById(id)); }
    @PatchMapping("/{id}/status") public ResponseEntity<Order> updateStatus(@PathVariable Long id, @RequestParam OrderStatus status){ return ResponseEntity.ok(service.updateStatus(id,status)); }
    @GetMapping("/health") public ResponseEntity<String> health(){ return ResponseEntity.ok("Order service running"); }
}
