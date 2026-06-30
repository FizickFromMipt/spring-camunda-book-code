# Глава 4. Service Task и Java Delegates

Фрагменты к главе 4. Код неполный и не собирается: показана структура делегата
и внедрение Spring-сервисов, бизнес-логика опущена. Полная реализация в тексте
главы.

## Файлы

- `src/main/java/com/techstore/order/delegate/ValidateOrderDelegate.java`
  анатомия JavaDelegate, паттерн «прочитал, обработал, записал» (раздел 4.2)
- `src/main/java/com/techstore/order/delegate/CalculateCostDelegate.java`
  инъекция Spring-сервисов в делегат через конструктор (раздел 4.3)
- `src/main/java/com/techstore/order/service/PricingService.java`
  сервис расчёта стоимости (раздел 4.3)
- `src/main/java/com/techstore/order/service/DiscountService.java`
  сервис расчёта скидки (раздел 4.3)

Навигация по всем главам на ветке `main`.
