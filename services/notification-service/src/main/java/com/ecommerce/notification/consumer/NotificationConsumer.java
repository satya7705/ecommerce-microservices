package com.ecommerce.notification.consumer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.util.Map;
@Component @Slf4j
public class NotificationConsumer {
    @KafkaListener(topics="order.created", groupId="notification-group")
    public void onOrderCreated(Map<String,Object> e){
        log.info("[NOTIFICATION] Order Created — orderId:{}, userId:{}", e.get("orderId"), e.get("userId"));
        sendEmail("Order Confirmed", "Order #"+e.get("orderId")+" placed!", String.valueOf(e.get("userId")));
    }
    @KafkaListener(topics="payment.completed", groupId="notification-group")
    public void onPaymentCompleted(Map<String,Object> e){
        log.info("[NOTIFICATION] Payment Completed — paymentId:{}", e.get("paymentId"));
        sendEmail("Payment Successful", "Payment received for order #"+e.get("orderId"), String.valueOf(e.getOrDefault("userId","unknown")));
    }
    @KafkaListener(topics="payment.failed", groupId="notification-group")
    public void onPaymentFailed(Map<String,Object> e){
        log.warn("[NOTIFICATION] Payment Failed — orderId:{}", e.get("orderId"));
        sendEmail("Payment Failed", "Payment failed for order #"+e.get("orderId")+". Please retry.", String.valueOf(e.getOrDefault("userId","unknown")));
    }
    @KafkaListener(topics="order.status.updated", groupId="notification-group")
    public void onOrderStatusUpdate(Map<String,Object> e){
        log.info("[NOTIFICATION] Order Status — orderId:{}, status:{}", e.get("orderId"), e.get("eventType"));
        sendEmail("Order Update", "Order #"+e.get("orderId")+" → "+e.get("eventType"), String.valueOf(e.get("userId")));
    }
    @KafkaListener(topics="inventory.low", groupId="notification-group")
    public void onLowInventory(Map<String,Object> e){
        log.warn("[NOTIFICATION] LOW STOCK ALERT — productId:{}, qty:{}", e.get("productId"), e.get("quantity"));
    }
    private void sendEmail(String subject, String body, String userId){
        // TODO: integrate AWS SES / SendGrid / Twilio
        log.info("[EMAIL SENT] to userId:{} | subject:{} | body:{}", userId, subject, body);
    }
}
