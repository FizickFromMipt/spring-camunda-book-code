package com.techstore.order.service;

import org.camunda.bpm.engine.RuntimeService;
import org.springframework.stereotype.Service;

// Миграция запущенных экземпляров между версиями процесса (раздел 16.3)
@Service
public class MigrationService {

    private final RuntimeService runtimeService;

    public MigrationService(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    public void migrate(String sourceDefId, String targetDefId) {
        // Глава 16.3:
        // 1. построить план createMigrationPlan(sourceDefId, targetDefId).mapEqualActivities().build()
        // 2. при необходимости проверить план через plan.validate()
        // 3. выполнить newMigration(plan).processInstanceQuery(...).execute()
    }
}
