package com.techstore.order.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("autoApproveDelegate")
public class AutoApproveDelegate implements JavaDelegate {

    private static final Logger log =
            LoggerFactory.getLogger(AutoApproveDelegate.class);

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 6.8

        // Шаг 1. Прочитать orderId и finalPrice из переменных процесса

        // Шаг 2. Установить переменную approved в true (авто-одобрение)

        // Шаг 3. Записать факт автоматического одобрения в лог
    }
}
