package com.techstore.order.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

// Аудит в отдельной транзакции, не откатывается с процессом (раздел 9.5)
@Service
public class AuditService {

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logEvent(String event) {
        // Глава 9.5:
        // 1. сохранить новую запись аудита через репозиторий
        // 2. операция должна пережить откат транзакции Camunda
    }
}
