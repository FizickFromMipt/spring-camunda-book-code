package com.techstore.order.controller;

import org.camunda.bpm.engine.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/{taskId}/complete")
    public ResponseEntity<String> completeTask(@PathVariable String taskId,
                                               @RequestBody Map<String, Object> formData) {
        // Глава 5.5

        // Шаг 1. Собрать переменные из полей формы (approved, operatorComment)

        // Шаг 2. Завершить задачу через taskService.complete(taskId, variables)

        // Шаг 3. Вернуть подтверждение
        return null;
    }
}
