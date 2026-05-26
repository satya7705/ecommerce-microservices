package com.ecommerce.order.event;
import lombok.*;
import java.math.BigDecimal;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class OrderEvent {
    private Long orderId;
    private String userId, eventType;
    private BigDecimal totalAmount;
}
