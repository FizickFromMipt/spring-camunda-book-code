package com.techstore.order.service;

import org.springframework.stereotype.Service;

@Service
public class PricingService {

    // Глава 4.3: применить скидку к сумме заказа
    public int applyDiscount(int total, int discountPercent) {
        return total;
    }
}
