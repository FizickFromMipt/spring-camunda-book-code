package com.techstore.order.delegate;

import com.techstore.order.service.PricingService;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

// Делегат применяет скидку, рассчитанную DMN-таблицей (раздел 12.8)
@Component("calculateCostDelegate")
public class CalculateCostDelegate implements JavaDelegate {

    private final PricingService pricingService;

    public CalculateCostDelegate(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 12.8:
        // 1. прочитать orderTotal и discount из переменных (discount уже задан DMN)
        // 2. посчитать finalPrice через pricingService.applyDiscount(orderTotal, discount)
        // 3. сохранить finalPrice в переменную процесса
    }
}
