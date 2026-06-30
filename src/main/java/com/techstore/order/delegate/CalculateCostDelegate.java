package com.techstore.order.delegate;

import com.techstore.order.service.DiscountService;
import com.techstore.order.service.PricingService;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("calculateCostDelegate")
public class CalculateCostDelegate implements JavaDelegate {

    private final PricingService pricingService;
    private final DiscountService discountService;

    public CalculateCostDelegate(PricingService pricingService,
                                 DiscountService discountService) {
        this.pricingService = pricingService;
        this.discountService = discountService;
    }

    @Override
    public void execute(DelegateExecution execution) {
        // Глава 4.3

        // Рассчитать скидку и итоговую стоимость через сервисы,
        // записать discount и finalPrice в переменные процесса
    }
}
