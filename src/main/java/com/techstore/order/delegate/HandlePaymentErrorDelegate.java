package com.techstore.order.delegate;

import com.techstore.order.repository.OrderRepository;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("handlePaymentErrorDelegate")
public class HandlePaymentErrorDelegate implements JavaDelegate {

    private static final Logger log =
            LoggerFactory.getLogger(HandlePaymentErrorDelegate.class);

    private final OrderRepository orderRepository;

    public HandlePaymentErrorDelegate(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 13.7:
        // 1. прочитать orderId и paymentErrorCode (код приходит из Error Boundary Event,
        //    перехватившего BpmnError из ProcessPaymentDelegate)
        // 2. залогировать причину отказа
        // 3. найти заказ и выставить статус PAYMENT_FAILED
        // 4. записать cancelled и cancellationReason в переменные
        throw new UnsupportedOperationException("Глава 13.7: реализуйте обработку ошибки оплаты");
    }
}
