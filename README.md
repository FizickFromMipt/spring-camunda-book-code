# Глава 21. Архитектурные паттерны и реальные сценарии

Фрагменты трёх паттернов главы: Saga (компенсируемые шаги через Kafka),
Event-Driven Architecture (корреляция событий с процессом) и CQRS (разделение
командной и запросной модели).

## Файлы

- `src/main/java/com/techstore/order/delegate/ReserveStockDelegate.java`
  Saga-шаг: команда резервирования товара в топик stock-commands (раздел 21.6)
- `src/main/java/com/techstore/order/listener/StockEventListener.java`
  EDA: @KafkaListener, корреляция события склада с процессом (раздел 21.6)
- `src/main/java/com/techstore/order/controller/OrderCommandController.java`
  CQRS: командная сторона, запуск процессов и корреляция (раздел 21.5)
- `src/main/java/com/techstore/order/controller/OrderQueryController.java`
  CQRS: запросная сторона, чтение Read Model (раздел 21.5)
