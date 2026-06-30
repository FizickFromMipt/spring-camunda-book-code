package com.techstore.order.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("processItemDelegate")
public class ProcessItemDelegate implements JavaDelegate {

    private static final Logger log =
            LoggerFactory.getLogger(ProcessItemDelegate.class);

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 8.6

        // Шаг 1. Прочитать orderId и текущий элемент item из переменных execution

        // Шаг 2. Прочитать встроенные переменные multi-instance: loopCounter, nrOfInstances

        // Шаг 3. Залогировать обработку позиции

        // Шаг 4. Записать результат обработки позиции в переменные процесса
    }
}
