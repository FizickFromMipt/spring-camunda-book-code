package com.techstore.order.listener;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// Execution Listener на уровне процесса (раздел 9.7)
@Component("orderProcessListener")
public class OrderProcessListener implements ExecutionListener {

    private static final Logger log =
            LoggerFactory.getLogger(OrderProcessListener.class);

    @Override
    public void notify(DelegateExecution execution) {
        // Глава 9.7:
        // 1. прочитать orderId и execution.getEventName()
        // 2. для события start залогировать начало процесса
        // 3. для события end залогировать завершение процесса
    }
}
