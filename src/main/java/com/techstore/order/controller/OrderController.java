package com.techstore.order.controller;

import org.camunda.bpm.engine.RuntimeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final RuntimeService runtimeService;

    public OrderController(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody Map<String, Object> orderData) {
        // Глава 8.6

        // Шаг 1. Извлечь orderId из orderData

        // Шаг 2. Собрать переменные процесса, включая items как список позиций заказа

        // Шаг 3. Запустить order-process с businessKey orderId

        // Шаг 4. Вернуть ID запущенного экземпляра
        return null;
    }
}
