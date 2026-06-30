package com.techstore.order.listener;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// Task Listener на User Task подтверждения (раздел 9.7)
@Component("taskNotificationListener")
public class TaskNotificationListener implements TaskListener {

    private static final Logger log =
            LoggerFactory.getLogger(TaskNotificationListener.class);

    @Override
    public void notify(DelegateTask task) {
        // Глава 9.7:
        // 1. прочитать переменную orderId
        // 2. по task.getEventName() разветвить create / assignment / complete
        // 3. для complete прочитать approved и залогировать результат
    }
}
