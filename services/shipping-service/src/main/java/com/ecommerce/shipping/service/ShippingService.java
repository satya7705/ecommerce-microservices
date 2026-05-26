package com.ecommerce.shipping.service;
import com.ecommerce.shipping.entity.Shipment;
import com.ecommerce.shipping.repository.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;
@Service @RequiredArgsConstructor @Slf4j
public class ShippingService {
    private final ShipmentRepository repo;
    private final KafkaTemplate<String,Object> kafka;
    public Shipment create(Shipment s){
        s.setTrackingNumber("TRK"+UUID.randomUUID().toString().substring(0,8).toUpperCase());
        s.setStatus("PROCESSING"); s.setCreatedAt(LocalDateTime.now()); s.setEstimatedDelivery(LocalDateTime.now().plusDays(5));
        Shipment saved=repo.save(s);
        kafka.send("shipment.created", Map.of("shipmentId",saved.getId(),"orderId",saved.getOrderId(),"trackingNumber",saved.getTrackingNumber()));
        return saved;
    }
    public Shipment getByOrderId(Long orderId){ return repo.findByOrderId(orderId).orElseThrow(()->new RuntimeException("Shipment not found for order: "+orderId)); }
    public Shipment track(String trackingNumber){ return repo.findByTrackingNumber(trackingNumber).orElseThrow(()->new RuntimeException("Not found: "+trackingNumber)); }
    public Shipment updateStatus(String id, String status){
        Shipment s=repo.findById(id).orElseThrow(()->new RuntimeException("Not found: "+id));
        s.setStatus(status);
        if("SHIPPED".equals(status)) s.setShippedAt(LocalDateTime.now());
        if("DELIVERED".equals(status)) s.setDeliveredAt(LocalDateTime.now());
        Shipment saved=repo.save(s);
        kafka.send("shipment.dispatched", Map.of("shipmentId",saved.getId(),"orderId",saved.getOrderId(),"status",status));
        return saved;
    }
}
