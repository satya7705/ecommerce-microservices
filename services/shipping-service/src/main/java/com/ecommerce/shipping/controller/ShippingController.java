package com.ecommerce.shipping.controller;
import com.ecommerce.shipping.entity.Shipment;
import com.ecommerce.shipping.service.ShippingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/shipping") @RequiredArgsConstructor
public class ShippingController {
    private final ShippingService service;
    @PostMapping public ResponseEntity<Shipment> create(@RequestBody Shipment s){ return ResponseEntity.status(201).body(service.create(s)); }
    @GetMapping("/order/{orderId}") public ResponseEntity<Shipment> byOrder(@PathVariable Long orderId){ return ResponseEntity.ok(service.getByOrderId(orderId)); }
    @GetMapping("/track/{trackingNumber}") public ResponseEntity<Shipment> track(@PathVariable String trackingNumber){ return ResponseEntity.ok(service.track(trackingNumber)); }
    @PatchMapping("/{id}/status") public ResponseEntity<Shipment> status(@PathVariable String id, @RequestParam String status){ return ResponseEntity.ok(service.updateStatus(id,status)); }
    @GetMapping("/health") public ResponseEntity<String> health(){ return ResponseEntity.ok("Shipping service running"); }
}
