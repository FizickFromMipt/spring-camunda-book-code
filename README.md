# Глава 10. REST API и внешние клиенты

Работа с процессом через REST API Camunda и паттерн External Task: внешний
воркер забирает задачи по Fetch and Lock и сообщает движку результат.

## Файлы

- `src/main/java/com/techstore/order/worker/NotificationWorker.java`
  External Task воркер на топик send-notification через ExternalTaskClient (раздел 10.5)
- `src/main/java/com/techstore/order/controller/OrderController.java`
  REST-эндпоинты заказа: запуск, задачи, завершение, подтверждение оплаты (раздел 10.2)
