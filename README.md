# Глава 12. DMN. Таблицы решений

Бизнес-правила расчёта скидки переезжают из Java в DMN-таблицу. Скидку
определяет таблица решений `discount-decision`, а Java-код применяет результат.

## Файлы

- `src/main/java/com/techstore/order/service/DiscountDecisionService.java`
  программный вызов DMN через DecisionService (раздел 12.6)
- `src/main/java/com/techstore/order/delegate/CalculateCostDelegate.java`
  делегат применяет скидку из переменной discount (раздел 12.8)
- `src/main/resources/dmn/discount-decision.dmn.fragment`
  фрагмент таблицы решений: входы, выход, Hit Policy UNIQUE (раздел 12.4)
