package com.techstore.order.controller;

import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final RuntimeService runtimeService;
    private final TaskService taskService;

    public OrderController(RuntimeService runtimeService, TaskService taskService) {
        this.runtimeService = runtimeService;
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> createOrder(@RequestBody Map<String, Object> orderData) {
        // Глава 10.2
        // 1. собрать переменные процесса из orderData (orderId, customerName, orderTotal, items)
        // 2. запустить order-process по businessKey = orderId
        // 3. вернуть processInstanceId и orderId
        return null;
    }

    @GetMapping("/{orderId}/tasks")
    public ResponseEntity<List<Map<String, String>>> getOrderTasks(@PathVariable String orderId) {
        // Глава 10.2
        // 1. найти активные задачи по processInstanceBusinessKey = orderId
        // 2. вернуть для каждой taskId, имя, исполнителя и время создания
        return null;
    }

    @PostMapping("/{orderId}/tasks/{taskId}/complete")
    public ResponseEntity<Map<String, String>> completeTask(@PathVariable String orderId,
                                                            @PathVariable String taskId,
                                                            @RequestBody Map<String, Object> variables) {
        // Глава 10.2
        // завершить задачу taskId с переданными переменными
        return null;
    }

    @PostMapping("/{orderId}/payment")
    public ResponseEntity<Map<String, String>> confirmPayment(@PathVariable String orderId,
                                                             @RequestBody Map<String, Object> paymentData) {
        // Глава 10.2
        // 1. скоррелировать сообщение payment-received по businessKey = orderId
        // 2. передать в корреляцию переменные оплаты
        return null;
    }
}
