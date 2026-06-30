package com.techstore.order.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("processPaymentDelegate")
public class ProcessPaymentDelegate implements JavaDelegate {

    private static final Logger log =
            LoggerFactory.getLogger(ProcessPaymentDelegate.class);

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 7.7

        // Шаг 1. Прочитать orderId, paymentId, paymentAmount из переменных процесса

        // Шаг 2. Записать факт оплаты в лог

        // Шаг 3. Установить переменную paid в true
    }
}
