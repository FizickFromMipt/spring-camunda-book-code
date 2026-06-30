# Глава 15. Безопасность и авторизация

Два уровня защиты order-service: Spring Security с HTTP Basic и ролями и
авторизация Camunda на уровне задач и процессов. Тела методов заменены шагами.

## Файлы

- `src/main/java/com/techstore/order/config/SecurityConfig.java`
  Spring Security: SecurityFilterChain, UserDetailsService, PasswordEncoder (раздел 15.2)
- `src/main/java/com/techstore/order/config/AuthorizationInitializer.java`
  GRANT-авторизации Camunda для группы operators (раздел 15.4)
