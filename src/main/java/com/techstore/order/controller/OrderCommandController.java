package com.techstore.order.controller;

import org.camunda.bpm.engine.RuntimeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// CQRS: командная сторона запускает процессы и меняет состояние (раздел 21.5)
@RestController
@RequestMapping("/api/orders")
public class OrderCommandController {

    private final RuntimeService runtimeService;

    public OrderCommandController(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest request) {
        // Глава 21.5:
        // запустить order-process по businessKey orderId с переменными запроса
        return ResponseEntity.accepted().build();
    }

    @PostMapping("/{orderId}/payment")
    public ResponseEntity<?> confirmPayment(@PathVariable String orderId,
                                            @RequestBody PaymentRequest request) {
        // Глава 21.5:
        // скоррелировать payment-received по businessKey orderId с переменными оплаты
        return ResponseEntity.ok().build();
    }
}
