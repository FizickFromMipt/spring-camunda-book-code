package com.techstore.order.config;

import io.micrometer.core.instrument.MeterRegistry;
import org.camunda.bpm.engine.ManagementService;
import org.camunda.bpm.engine.RuntimeService;
import org.springframework.stereotype.Component;

@Component
public class CamundaMetrics {

    public CamundaMetrics(MeterRegistry registry,
                          RuntimeService runtimeService,
                          ManagementService managementService) {
        // Глава 17.2: зарегистрировать Gauge активных экземпляров процесса
        // 1. Gauge.builder("camunda.process.instances.active", runtimeService, ...)
        // 2. лямбда считает createProcessInstanceQuery().processDefinitionKey("order-process").active().count()
        // 3. tag("process", "order-process"), register(registry)

        // Глава 17.2: зарегистрировать Gauge открытых инцидентов
        // Gauge.builder("camunda.incidents.open", ...) с createIncidentQuery().count()

        // Глава 17.2: зарегистрировать Gauge ожидающих Job-ов
        // Gauge.builder("camunda.jobs.waiting", ...) с createJobQuery().active().count()
    }
}
