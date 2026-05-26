package com.ecommerce.payment.controller;
import com.ecommerce.payment.entity.Payment;
import com.ecommerce.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/payments") @RequiredArgsConstructor
public class PaymentController {
    private final PaymentService service;
    @PostMapping public ResponseEntity<Payment> process(@RequestBody Payment p){ return ResponseEntity.status(201).body(service.process(p)); }
    @GetMapping("/order/{orderId}") public ResponseEntity<Payment> byOrder(@PathVariable Long orderId){ return ResponseEntity.ok(service.getByOrderId(orderId)); }
    @GetMapping("/user/{userId}") public ResponseEntity<List<Payment>> byUser(@PathVariable String userId){ return ResponseEntity.ok(service.getByUserId(userId)); }
    @GetMapping("/health") public ResponseEntity<String> health(){ return ResponseEntity.ok("Payment service running"); }
}
