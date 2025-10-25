package com.order_tracking_system.service;

import com.order_tracking_system.entity.Order;
import com.order_tracking_system.generic.AppConstants.OrderStatus;
import com.order_tracking_system.kafka.OrderEventPublisher;
import com.order_tracking_system.redis.RedisCacheService;
import com.order_tracking_system.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderEventPublisher publisher;
    private final RedisCacheService cacheService;

    public Order createOrder(String product, int quantity, double price, String customerName, String customerEmail) {
        Order order = Order.builder()
                .product(product)
                .quantity(quantity)
                .price(price)
                .customerName(customerName)
                .customerEmail(customerEmail)
                .status(OrderStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .build();

        Order saved = orderRepository.save(order);
        publisher.sendOrderCreatedEvent(saved);
        cacheService.saveOrder(saved);

        return saved;
    }

    public Optional<Order> getOrder(Long id){
        Order orderFromCache = cacheService.getOrder(id);
        if(orderFromCache != null) return Optional.of(orderFromCache);

        Order order = orderRepository.findById(id).orElseThrow();
        cacheService.saveOrder(order);
        return Optional.of(order);
    }

    public Order updateOrderStatus(Long id, OrderStatus status){
        Order order = orderRepository.findById(id).orElseThrow();

        order.setStatus(status);
        Order updated = orderRepository.save(order);
        cacheService.saveOrder(updated);

        return updated;
    }
}
