package com.techstore.order.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("cancelOrderDelegate")
public class CancelOrderDelegate implements JavaDelegate {

    private static final Logger log =
            LoggerFactory.getLogger(CancelOrderDelegate.class);

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 7.7

        // Шаг 1. Прочитать orderId из переменных процесса

        // Шаг 2. Установить cancelled в true и причину отмены

        // Шаг 3. Записать отмену заказа в лог
    }
}
