# Глава 11. Работа с базой данных

Бизнес-данные заказа переезжают из переменных процесса в собственные таблицы:
JPA-сущность, репозиторий Spring Data и делегат, сохраняющий заказ.

## Файлы

- `src/main/java/com/techstore/order/entity/Order.java`
  JPA-сущность заказа с аннотациями полей (раздел 11.3)
- `src/main/java/com/techstore/order/repository/OrderRepository.java`
  репозиторий JpaRepository с запросом findByOrderId (раздел 11.3)
- `src/main/java/com/techstore/order/delegate/ValidateOrderDelegate.java`
  делегат с инъекцией репозиториев, сохраняющий заказ (раздел 11.3)
