package com.order_tracking_system.kafka;


import com.order_tracking_system.entity.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderEventListener {

    @KafkaListener(topics = "order-events", groupId = "order-tracking-group")
    public void listen(Order order){
        log.info("📦 Received Order Event: ID={} Product={} Customer={}",
                order.getId(), order.getProduct(), order.getCustomerName());
    }
}
