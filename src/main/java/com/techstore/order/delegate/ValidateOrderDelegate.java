package com.techstore.order.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.techstore.order.service.WarehouseService;

@Component("validateOrder")
public class ValidateOrderDelegate implements JavaDelegate {

    @Autowired
    private WarehouseService warehouseService;

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 1.2

        // Шаг 1. Прочитать переменную процесса order

        // Шаг 2. Проверить наличие товара на складе через warehouseService

        // Шаг 3. Записать результат в переменную процесса itemsAvailable
    }
}
