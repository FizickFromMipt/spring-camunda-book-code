package com.techstore.order.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("processOrderDelegate")
public class ProcessOrderDelegate implements JavaDelegate {

    private static final Logger log =
            LoggerFactory.getLogger(ProcessOrderDelegate.class);

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 3.5

        // Шаг 1. Прочитать переменные заказа через execution.getVariable

        // Шаг 2. Выполнить бизнес-логику шага

        // Шаг 3. Записать результат через execution.setVariable
    }
}
