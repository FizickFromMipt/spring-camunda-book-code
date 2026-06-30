package com.techstore.order.config;

import org.camunda.bpm.spring.boot.starter.configuration.CamundaBpmPluginConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Программная настройка Process Engine (раздел 9.2)
@Configuration
public class CamundaConfig {

    @Bean
    public CamundaBpmPluginConfiguration customConfig() {
        // Глава 9.2: вернуть лямбду, модифицирующую ProcessEngineConfiguration
        // 1. включить Job Executor
        // 2. выставить history-level в FULL
        return null;
    }
}
