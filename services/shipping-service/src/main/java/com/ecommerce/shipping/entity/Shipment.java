package com.ecommerce.shipping.entity;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
@Document(collection="shipments") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Shipment {
    @Id private String id;
    private Long orderId;
    private String userId, trackingNumber, carrier, status;
    private String fromAddress, toAddress;
    private LocalDateTime estimatedDelivery, shippedAt, deliveredAt, createdAt;
}
