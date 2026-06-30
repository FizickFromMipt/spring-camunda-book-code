# Глава 2. Подготовка окружения

Фрагменты показывают каркас стартового проекта: точку входа Spring Boot,
ключевые Camunda-зависимости и основные настройки. Полные `pom.xml` и
`application.yml` опущены и помечены комментариями.

## Файлы

- `src/main/java/com/techstore/order/OrderServiceApplication.java`
  точка входа `@SpringBootApplication` (раздел 2.3)
- `pom-fragment.xml`
  ключевые зависимости Camunda webapp и rest (раздел 2.2)
- `src/main/resources/application.yml`
  admin-user, фильтр, schema-update, datasource H2 (разделы 2.4 и 2.5)
