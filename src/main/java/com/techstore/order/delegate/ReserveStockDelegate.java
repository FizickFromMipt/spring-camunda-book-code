package com.techstore.order.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

// Saga-шаг: команда резервирования товара через Kafka (раздел 21.6)
@Component("reserveStock")
public class ReserveStockDelegate implements JavaDelegate {

    private static final Logger log =
            LoggerFactory.getLogger(ReserveStockDelegate.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public ReserveStockDelegate(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 21.6:
        // 1. прочитать orderId и items из переменных процесса
        // 2. собрать команду {orderId, items, action=RESERVE}
        // 3. отправить её в топик stock-commands по ключу orderId
    }
}
