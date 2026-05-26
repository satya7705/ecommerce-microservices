package com.ecommerce.payment.service;
import com.ecommerce.payment.entity.*;
import com.ecommerce.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.util.*;
@Service @RequiredArgsConstructor @Slf4j
public class PaymentService {
    private final PaymentRepository repo;
    private final KafkaTemplate<String,Object> kafka;
    public Payment process(Payment p){
        p.setStatus(PaymentStatus.PROCESSING);
        p.setTransactionId(UUID.randomUUID().toString());
        boolean success = Math.random() > 0.1;
        p.setStatus(success ? PaymentStatus.COMPLETED : PaymentStatus.FAILED);
        Payment saved=repo.save(p);
        kafka.send(success ? "payment.completed" : "payment.failed", Map.of("paymentId",saved.getId(),"orderId",saved.getOrderId(),"status",saved.getStatus().name()));
        log.info("Payment {} for order {}: {}", saved.getId(), saved.getOrderId(), saved.getStatus());
        return saved;
    }
    public Payment getByOrderId(Long orderId){ return repo.findByOrderId(orderId).orElseThrow(()->new RuntimeException("Payment not found for order: "+orderId)); }
    public List<Payment> getByUserId(String userId){ return repo.findByUserId(userId); }
}
