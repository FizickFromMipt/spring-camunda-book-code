# Глава 6. Шлюзы. Ветвление и слияние потоков

Ключевые приёмы главы: делегат автоматического одобрения, влияющий на ветвление
через переменную `approved`, и фрагмент Exclusive Gateway с условиями на
исходящих потоках и Default Flow.

## Файлы

- `src/main/java/com/techstore/order/delegate/AutoApproveDelegate.java`
  ветка авто-одобрения мелких заказов, ставит `approved = true` (раздел 6.8)
- `src/main/resources/bpmn/order-process.bpmn.fragment`
  условия на Sequence Flow и Default Flow расходящегося шлюза (разделы 6.3, 6.4)
