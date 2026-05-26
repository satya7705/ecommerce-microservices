package com.ecommerce.payment.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="payments") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Payment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private Long orderId;
    private String userId, transactionId;
    @Enumerated(EnumType.STRING) private PaymentStatus status;
    @Enumerated(EnumType.STRING) private PaymentMethod method;
    private BigDecimal amount;
    @Column(updatable=false) private LocalDateTime createdAt;
    @PrePersist protected void onCreate(){ createdAt=LocalDateTime.now(); }
}
