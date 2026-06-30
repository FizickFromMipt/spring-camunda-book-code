package com.techstore.order.service;

import com.techstore.order.model.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public void processOrder(Order order) {
        // Глава 1.2

        // Шаг 1. Проверить наличие на складе, при отсутствии уведомить и выйти

        // Шаг 2. Зарезервировать товар

        // Шаг 3. Запросить оплату

        // Шаг 4. Дождаться оплаты (Thread.sleep, состояние теряется при перезапуске)

        // Шаг 5. При успешной оплате запустить доставку, иначе отменить резерв
    }
}
