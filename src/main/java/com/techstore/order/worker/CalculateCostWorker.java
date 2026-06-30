package com.techstore.order.worker;

import com.techstore.order.service.PricingService;
import io.camunda.spring.client.annotation.JobWorker;
import io.camunda.spring.client.annotation.Variable;
import org.springframework.stereotype.Component;

import java.util.Map;

// Job Worker с внедрением сервиса через конструктор.
// Переменные процесса маппятся на параметры метода через @Variable.
@Component
public class CalculateCostWorker {

    private final PricingService pricingService;

    public CalculateCostWorker(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @JobWorker(type = "calculate-cost")
    public Map<String, Object> calculateCost(@Variable String orderId,
                                             @Variable Integer orderTotal,
                                             @Variable Integer discountPercent) {
        // Глава 20.6:
        // 1. посчитать итоговую цену через pricingService по orderTotal и discountPercent
        // 2. вернуть Map с finalPrice как новой переменной процесса
        return Map.of();
    }
}
