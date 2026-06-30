# Глава 19. Развёртывание

Глава про production-сборку, профили Spring, Docker, Docker Compose и
Kubernetes. Приведён фрагмент multi-stage Dockerfile как ключевой артефакт
контейнеризации.

## Файлы

- `Dockerfile.fragment`
  двухэтапная сборка образа: JDK и Maven собирают JAR, финальный образ на JRE (раздел 19.3)

Docker Compose с PostgreSQL, манифесты Kubernetes и CI/CD разобраны в тексте
главы.
