package com.techstore.order.config;

import org.camunda.bpm.engine.RuntimeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling
public class IncidentAlertService {

    private static final Logger log =
            LoggerFactory.getLogger(IncidentAlertService.class);

    private final RuntimeService runtimeService;

    public IncidentAlertService(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    @Scheduled(fixedRate = 60_000)
    public void checkIncidents() {
        // Глава 17.5:
        // 1. получить список через runtimeService.createIncidentQuery().list()
        // 2. если список не пуст, залогировать log.error с количеством инцидентов
        // 3. в цикле вывести процесс, шаг и сообщение каждого инцидента
        //    (точка интеграции со Slack, Telegram, PagerDuty)
    }
}
