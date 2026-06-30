# Глава 13. Обработка ошибок и компенсация

Делегат обработки бизнес-ошибки оплаты (перехват BpmnError через Error Boundary
Event) и компенсационный делегат для отката резерва товара (паттерн Saga).

## Файлы

- `src/main/java/com/techstore/order/delegate/HandlePaymentErrorDelegate.java`
  обработчик ошибки оплаты: фиксирует причину отказа и отменяет заказ (раздел 13.7)
- `src/main/java/com/techstore/order/delegate/CancelReservationDelegate.java`
  компенсационный делегат: отмена резерва товара при откате (раздел 13.6)
