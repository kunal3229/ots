package com.order_tracking_system.controller;

import com.order_tracking_system.entity.Order;
import com.order_tracking_system.generic.AppConstants.OrderStatus;
import com.order_tracking_system.service.OrderService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/orders")
public class OrdersController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestParam String product,
                                             @RequestParam int quantity,
                                             @RequestParam double price,
                                             @RequestParam String customerName,
                                             @RequestParam String customerEmail){
        return ResponseEntity.ok(orderService.createOrder(product, quantity, price, customerName, customerEmail));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id){
        return ResponseEntity.ok(orderService.getOrder(id).orElseThrow());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(@PathVariable Long id, @RequestParam OrderStatus status){
        return ResponseEntity.ok(orderService.updateOrderStatus(id, status));
    }
}
