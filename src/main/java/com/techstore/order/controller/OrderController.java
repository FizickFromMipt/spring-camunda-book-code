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
        // Глава 3.5

        // Шаг 1. Собрать переменные заказа (orderId, customerName, orderTotal) в Map

        // Шаг 2. Запустить процесс order-process с переменными через RuntimeService

        // Шаг 3. Вернуть ответ с ID запущенного экземпляра
        return null;
    }
}
