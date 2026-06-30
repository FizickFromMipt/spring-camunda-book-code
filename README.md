# Глава 17. Мониторинг и наблюдаемость

Кастомные метрики Camunda через Micrometer и автоматические алерты на инциденты.
Реализуйте тела методов по маркерам разделов главы.

## Файлы

- `src/main/java/com/techstore/order/config/CamundaMetrics.java`
  Gauge-метрики Camunda (активные экземпляры, инциденты, Job-ы) для Prometheus (раздел 17.2)
- `src/main/java/com/techstore/order/config/IncidentAlertService.java`
  периодическая проверка инцидентов через @Scheduled с алертом (раздел 17.5)
