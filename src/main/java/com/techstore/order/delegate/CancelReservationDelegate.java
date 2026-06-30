package com.techstore.order.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("cancelReservationDelegate")
public class CancelReservationDelegate implements JavaDelegate {

    private static final Logger log =
            LoggerFactory.getLogger(CancelReservationDelegate.class);

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 13.6:
        // компенсационный хэндлер (Saga), вызывается Compensation Throw Event
        // только если шаг резервирования уже был выполнен
        // 1. прочитать orderId из переменных процесса
        // 2. залогировать компенсацию
        // 3. отменить резерв товара (обратная операция к резервированию)
        throw new UnsupportedOperationException("Глава 13.6: реализуйте отмену резерва");
    }
}
