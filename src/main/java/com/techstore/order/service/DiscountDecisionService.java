package com.techstore.order.service;

import org.camunda.bpm.engine.DecisionService;
import org.springframework.stereotype.Component;

// Программный вызов DMN-таблицы через DecisionService (раздел 12.6)
@Component
public class DiscountDecisionService {

    private final DecisionService decisionService;

    public DiscountDecisionService(DecisionService decisionService) {
        this.decisionService = decisionService;
    }

    public int evaluateDiscount(int orderTotal) {
        // Глава 12.6:
        // 1. собрать входные переменные через Variables.createVariables().putValue("orderTotal", orderTotal)
        // 2. вызвать decisionService.evaluateDecisionTableByKey("discount-decision", vars)
        // 3. вернуть result.getSingleEntry()
        return 0;
    }
}
