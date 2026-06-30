# Глава 14. Тестирование процессов

JUnit-тесты процесса и DMN-таблицы на camunda-bpm-assert и Spring Boot Test.
Тела тестов убраны, оставлены аннотации, объявления и краткие шаги.

## Файлы

- `src/test/java/com/techstore/order/OrderProcessTest.java`
  интеграционные тесты процесса: авто-одобрение, ветка с User Task, оплата (раздел 14.7)
- `src/test/java/com/techstore/order/DiscountDecisionTest.java`
  параметризованный тест DMN-таблицы на граничных значениях (раздел 14.6)
