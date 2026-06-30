package com.techstore.order;

import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.camunda.bpm.engine.test.assertions.bpmn.BpmnAwareTests.*;

@SpringBootTest
class OrderProcessTest {

    @Autowired
    private RuntimeService runtimeService;

    @Autowired
    private TaskService taskService;

    @Test
    void shouldAutoApproveSmallOrder() {
        // Глава 14.7:
        // 1. запустить order-process с orderTotal < 50000
        // 2. проверить hasPassed("Activity_AutoApprove")
        // 3. проверить isWaitingAt("Event_WaitPayment")
    }

    @Test
    void shouldRequireApprovalForLargeOrder() {
        // Глава 14.7:
        // 1. запустить order-process с orderTotal >= 50000
        // 2. проверить isWaitingAt("Activity_ApproveOrder")
        // 3. проверить task().hasCandidateGroup("operators")
    }

    @Test
    void shouldContinueAfterApproval() {
        // Глава 14.7:
        // 1. запустить крупный заказ, дождаться User Task
        // 2. завершить задачу: taskService.complete(taskId, approved=true)
        // 3. проверить isWaitingAt("Event_WaitPayment")
    }

    @Test
    void shouldCompleteAfterPayment() {
        // Глава 14.7:
        // 1. запустить мелкий заказ, проверить ожидание оплаты
        // 2. коррелировать сообщение payment-received, выполнить execute(job())
        // 3. проверить isWaitingAt("Activity_SendNotification")
    }
}
