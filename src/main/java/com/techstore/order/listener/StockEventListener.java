package com.techstore.order.listener;

import org.camunda.bpm.engine.RuntimeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

// EDA: корреляция события склада с ждущим процессом (раздел 21.6)
@Component
public class StockEventListener {

    private static final Logger log =
            LoggerFactory.getLogger(StockEventListener.class);

    private final RuntimeService runtimeService;

    public StockEventListener(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    @KafkaListener(topics = "stock-events", groupId = "order-service")
    public void onStockEvent(Map<String, Object> event) {
        // Глава 21.6:
        // 1. прочитать orderId и status из события
        // 2. определить признак reserved по статусу
        // 3. скоррелировать сообщение stock-reserved по businessKey orderId,
        //    передав переменную stockReserved
    }
}
