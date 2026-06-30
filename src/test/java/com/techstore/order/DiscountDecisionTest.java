package com.techstore.order;

import org.camunda.bpm.engine.DecisionService;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DiscountDecisionTest {

    @Autowired
    private DecisionService decisionService;

    @ParameterizedTest(name = "orderTotal={0}, discount={1}%")
    @CsvSource({
            "150000, 15",
            "99999,  10",
            "50000,  10",
            "49999,  5",
            "10000,  5",
            "9999,   0",
            "1,      0"
    })
    void shouldCalculateDiscount(int orderTotal, int expectedDiscount) {
        // Глава 14.6:
        // 1. вычислить таблицу discount-decision через decisionService
        // 2. передать orderTotal через createVariables().putValue(...)
        // 3. сравнить result.getSingleEntry() с expectedDiscount
    }
}
