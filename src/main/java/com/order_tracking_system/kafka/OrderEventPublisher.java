package com.order_tracking_system.kafka;

import com.order_tracking_system.entity.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderEventPublisher {

    private final KafkaTemplate<String, Order> kafkaTemplate;

    public void sendOrderCreatedEvent(Order order){
//        String message = "Order ID " + order.getId() + " created for product: " + order.getProduct();
        kafkaTemplate.send("order-events", order);

    }
}
