package com.techstore.order.worker;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.camunda.bpm.client.ExternalTaskClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class NotificationWorker {

    private static final Logger log =
            LoggerFactory.getLogger(NotificationWorker.class);

    private ExternalTaskClient client;

    @PostConstruct
    public void start() {
        // Глава 10.5
        // 1. создать ExternalTaskClient с baseUrl движка и asyncResponseTimeout (Long Polling)
        // 2. подписаться на топик send-notification, задать lockDuration, повесить handler
        // 3. в handler прочитать переменные задачи, отправить уведомление, вызвать complete
        // 4. открыть подписку через open()
    }

    @PreDestroy
    public void stop() {
        // Глава 10.5
        // если клиент создан, остановить его через client.stop()
    }
}
