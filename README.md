# Почему используется SecurityFilterChain

В задании указано реализовать класс-наследник `WebSecurityConfigurerAdapter`, но в данном проекте используется Spring Boot `4.0.5`.

В этой версии Spring Security класс `WebSecurityConfigurerAdapter` уже удалён и больше не используется. Вместо него применяется современный способ настройки безопасности через `SecurityFilterChain`.

Поэтому в проекте реализована конфигурация безопасности через `SecurityFilterChain`, так как это актуальный и поддерживаемый подход для используемой версии Spring Boot.

## Доступ к endpoint

- без авторизации доступен `GET /api/users`
- с авторизацией доступны:
  `GET /api/users/{id}`,
  `GET /api/users/search/by-name`,
  `GET /api/users/search/by-age`,
  `POST /api/users`,
  `PUT /api/users/{id}`,
  `DELETE /api/users/{id}`

## Данные для входа

- username: `user`
- password: `password`
