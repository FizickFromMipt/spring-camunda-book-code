# Глава 3. Первый процесс. Оформление заказа

Зародыш процесса оформления заказа: запуск `order-process` через REST-контроллер
и обработка шага в Java-делегате с чтением и записью переменных процесса.

## Файлы

- `src/main/java/com/techstore/order/controller/OrderController.java`
  REST-эндпоинт запуска процесса с переменными заказа (раздел 3.5)
- `src/main/java/com/techstore/order/delegate/ProcessOrderDelegate.java`
  делегат Service Task: чтение и установка переменных процесса (раздел 3.5)
