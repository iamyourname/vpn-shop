# VPNShop - Spring Boot example

Этот проект — минимальный web-сервис на Java (Spring Boot) для продажи подключений к VPN.
Ключевые возможности:
- Регистрация и логин (JWT)
- Просмотр тарифов (plans)
- Создание подписки (mock платеж)
- Генерация простого client.ovpn (токен-вставка)
- H2 in-memory DB для разработки
- Lombok для моделей

## Быстрый старт

```bash
mvn clean package -DskipTests
mvn spring-boot:run
```

H2 console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:vpnshopdb`)

## API

- `POST /auth/register` `{ "email", "password" }` -> returns `{ token }`
- `POST /auth/login` -> `{ token }`
- `GET /plans` -> list plans
- `POST /subscriptions/create/{planId}` (Authorization: Bearer <JWT>) -> create subscription (mock payment)
- `GET /subscriptions/download/{id}` -> download .ovpn for subscription owner

## Docker
Соберите jar и создайте образ:

```bash
mvn clean package -DskipTests
docker build -t vpnshop:latest .
docker run -p 8080:8080 vpnshop:latest
```

## Замечания

- PaymentService — заглушка. Интегрируйте Stripe / YooKassa / PayPal и настройте webhooks.
- Генерация реальных сертификатов должна выполняться средствами VPN-сервера (EasyRSA, etc.).
- Секреты (jwt.secret) храните в env variables / secret manager для production.
