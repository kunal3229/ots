package com.order_tracking_system.redis;

import com.order_tracking_system.entity.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
@RequiredArgsConstructor
@Slf4j
public class RedisCacheService {

    private final RedisTemplate<String, Object> redisTemplate;
    private static final String PREFIX = "order::";

    public Order getOrder(Long id) {
        try {
            Object cachedValue = redisTemplate.opsForValue().get(PREFIX + id);
            if (cachedValue instanceof Order) {
                return (Order) cachedValue;
            }
            return null;
        } catch (Exception e) {
            log.error("Error retrieving order from cache: ", e);
            return null;
        }
    }

    public void saveOrder(Order order) {
        try {
            redisTemplate.opsForValue().set(PREFIX + order.getId(), order, Duration.ofMinutes(10));
        } catch (Exception e) {
            log.error("Error saving order to cache: ", e);
        }
    }

    public void evictOrder(Long id){
        redisTemplate.delete(PREFIX+id);
    }


}
