# Глава 9. Глубокая интеграция Camunda и Spring Boot

Программная настройка Process Engine, Execution и Task listeners для
наблюдаемости процесса, сервис аудита в независимой транзакции. Тела методов
опущены, реализуйте их по тексту главы.

## Файлы

- `src/main/java/com/techstore/order/config/CamundaConfig.java`
  программная конфигурация движка через CamundaBpmPluginConfiguration (раздел 9.2)
- `src/main/java/com/techstore/order/listener/OrderProcessListener.java`
  Execution Listener: лог начала и конца процесса (раздел 9.7)
- `src/main/java/com/techstore/order/listener/TaskNotificationListener.java`
  Task Listener: лог create/assignment/complete для User Task (раздел 9.7)
- `src/main/java/com/techstore/order/service/AuditService.java`
  аудит в транзакции REQUIRES_NEW (раздел 9.5)
