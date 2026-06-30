package com.techstore.order.controller;

import io.camunda.client.CamundaClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

// Запуск процесса и корреляция сообщений через CamundaClient,
// вместо RuntimeService из Camunda 7.
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final CamundaClient camundaClient;

    public OrderController(CamundaClient camundaClient) {
        this.camundaClient = camundaClient;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createOrder(@RequestBody Map<String, Object> orderData) {
        // Глава 20.6:
        // 1. извлечь orderId из orderData
        // 2. запустить экземпляр командой newCreateInstanceCommand: bpmnProcessId order-process,
        //    latestVersion, variables(orderData), send().join()
        // 3. вернуть processInstanceKey и orderId
        return ResponseEntity.ok(Map.of());
    }

    @PostMapping("/{orderId}/payment")
    public ResponseEntity<Map<String, String>> confirmPayment(@PathVariable String orderId,
                                                              @RequestBody Map<String, Object> paymentData) {
        // Глава 20.6:
        // 1. опубликовать сообщение newPublishMessageCommand: messageName payment-received
        // 2. задать correlationKey равным orderId, передать variables(paymentData)
        // 3. отправить send().join() и вернуть подтверждение
        return ResponseEntity.ok(Map.of());
    }
}
