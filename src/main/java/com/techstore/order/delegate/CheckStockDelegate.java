package com.techstore.order.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// Новый делегат следующей версии процесса: проверка наличия на складе (раздел 16.5)
@Component("checkStockDelegate")
public class CheckStockDelegate implements JavaDelegate {

    private static final Logger log =
            LoggerFactory.getLogger(CheckStockDelegate.class);

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 16.5:
        // 1. прочитать orderId и items из переменных процесса
        // 2. проверить наличие позиций на складе
        // 3. записать inStock в переменные процесса
    }
}
