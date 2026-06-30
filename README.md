# Глава 8. Подпроцессы и переиспользование

Ключевые примеры главы: делегат обработки позиции в parallel multi-instance
подпроцессе и контроллер, передающий коллекцию позиций в процесс.

## Файлы

- `src/main/java/com/techstore/order/delegate/ProcessItemDelegate.java`
  обработка одной позиции multi-instance, чтение item и loopCounter (раздел 8.6)
- `src/main/java/com/techstore/order/controller/OrderController.java`
  запуск процесса с передачей списка `items` в переменные (раздел 8.6)
