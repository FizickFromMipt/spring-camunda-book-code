# Глава 7. События. Реакция на время и внешний мир

Делегаты для сценария ожидания оплаты: фиксация платежа по сообщению
`payment-received` и отмена заказа по таймауту Timer Boundary Event.

## Файлы

- `src/main/java/com/techstore/order/delegate/ProcessPaymentDelegate.java`
  фиксация оплаты после корреляции сообщения (раздел 7.7)
- `src/main/java/com/techstore/order/delegate/CancelOrderDelegate.java`
  отмена заказа по таймауту оплаты (раздел 7.7)
