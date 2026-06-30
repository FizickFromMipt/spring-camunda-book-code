package com.techstore.order.delegate;

import com.techstore.order.repository.OrderItemRepository;
import com.techstore.order.repository.OrderRepository;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

// Делегат сохраняет заказ в базу через репозитории (раздел 11.3)
@Component("validateOrderDelegate")
public class ValidateOrderDelegate implements JavaDelegate {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public ValidateOrderDelegate(OrderRepository orderRepository,
                                 OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 11.3:
        // 1. прочитать orderId, customerName, orderTotal из переменных
        // 2. собрать новый Order и сохранить через orderRepository.save
        // 3. сохранить позиции (items) через orderItemRepository, выставить orderValid
    }
}
