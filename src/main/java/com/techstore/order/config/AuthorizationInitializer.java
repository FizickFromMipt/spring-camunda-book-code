package com.techstore.order.config;

import org.camunda.bpm.engine.AuthorizationService;
import org.springframework.stereotype.Component;

@Component
public class AuthorizationInitializer {

    public void setupPermissions(AuthorizationService authorizationService) {
        // Глава 15.4:
        // 1. создать GRANT-авторизацию для группы operators на ресурс TASK
        // 2. добавить разрешения READ и TASK_WORK, сохранить
        // 3. создать GRANT на PROCESS_DEFINITION с разрешением READ, сохранить
    }
}
