package com.techstore.order.controller;

import com.techstore.order.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// CQRS: запросная сторона только читает Read Model (раздел 21.5)
@RestController
@RequestMapping("/api/orders")
public class OrderQueryController {

    private final OrderRepository orderRepository;

    public OrderQueryController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderView> getOrder(@PathVariable String orderId) {
        // Глава 21.5:
        // найти заказ через orderRepository.findByOrderId и вернуть представление
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public List<OrderView> listOrders(@RequestParam(required = false) String status) {
        // Глава 21.5:
        // вернуть список заказов, при наличии status отфильтровать по нему
        return List.of();
    }
}
