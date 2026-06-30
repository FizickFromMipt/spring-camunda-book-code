package com.techstore.order.config;

import org.camunda.bpm.engine.IdentityService;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class CamundaInitializer implements InitializingBean {

    private final IdentityService identityService;

    public CamundaInitializer(IdentityService identityService) {
        this.identityService = identityService;
    }

    @Override
    public void afterPropertiesSet() {
        // Глава 5.6

        // Шаг 1. Если группы operators ещё нет, создать её через newGroup и saveGroup

        // Шаг 2. Если пользователя ещё нет, создать через newUser, задать пароль, saveUser

        // Шаг 3. Связать пользователя с группой через createMembership
    }
}
