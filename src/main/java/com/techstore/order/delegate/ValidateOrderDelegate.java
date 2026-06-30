package com.techstore.order.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("validateOrderDelegate")
public class ValidateOrderDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        // Глава 4.2

        // Шаг 1. Прочитать переменные процесса: orderId, customerName, orderTotal

        // Шаг 2. Проверить заказ. При нарушении бросить
        //        BpmnError("VALIDATION_ERROR", ...)

        // Шаг 3. Записать результат валидации в переменную процесса
    }
}
