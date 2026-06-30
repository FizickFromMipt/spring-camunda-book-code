# Глава 20. Обзор Camunda 8 и миграция

Ключевые артефакты Camunda 8 и Zeebe: Job Workers вместо JavaDelegate и запуск
процесса через CamundaClient. Тела методов вырезаны, шаги описаны в комментариях.

## Файлы

- `src/main/java/com/techstore/order/worker/ValidateOrderWorker.java`
  Job Worker валидации с @JobWorker, @Variable и BpmnError (раздел 20.3)
- `src/main/java/com/techstore/order/worker/CalculateCostWorker.java`
  Job Worker расчёта стоимости с внедрением PricingService (раздел 20.6)
- `src/main/java/com/techstore/order/controller/OrderController.java`
  запуск процесса и корреляция сообщения через CamundaClient (раздел 20.6)
