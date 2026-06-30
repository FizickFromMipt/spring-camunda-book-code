package com.techstore.order.worker;

import io.camunda.spring.client.annotation.JobWorker;
import io.camunda.spring.client.annotation.Variable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Map;

// Job Worker Camunda 8: замена JavaDelegate из Camunda 7.
// Тип задачи validate-order соответствует zeebe:taskDefinition в BPMN.
@Component
public class ValidateOrderWorker {

    private static final Logger log =
            LoggerFactory.getLogger(ValidateOrderWorker.class);

    @JobWorker(type = "validate-order")
    public Map<String, Object> validateOrder(@Variable String orderId,
                                             @Variable Integer orderTotal) {
        // Глава 20.3:
        // 1. залогировать начало валидации заказа orderId
        // 2. если orderId пустой, бросить BpmnError с кодом VALIDATION_ERROR
        // 3. вернуть Map с признаком validated; пары станут переменными процесса
        return Map.of();
    }
}
