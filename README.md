# Безопасные методы

В проекте реализована безопасность на уровне методов с использованием:

- `@Secured`
- `@RolesAllowed`
- `@PreAuthorize`

## Пользователи

- `reader / password` — роль `READ`
- `writer / password` — роль `WRITE`
- `deleter / password` — роль `DELETE`
- `manager / password` — роли `WRITE`, `DELETE`

## Методы

- `GET /api/method-security/read` — доступ только для роли `READ` через `@Secured`
- `GET /api/method-security/write` — доступ только для роли `WRITE` через `@RolesAllowed`
- `GET /api/method-security/manage` — доступ для ролей `WRITE` или `DELETE` через `@PreAuthorize`
- `GET /api/method-security/profile?username=...` — доступ только если параметр `username` совпадает с именем текущего пользователя
