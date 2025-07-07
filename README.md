# Notification Microservice (Spring Boot + Kafka)

Микросервис для обработки уведомлений через Kafka

## 📌 Функциональность

- Получение сообщений из Kafka
- Обработка и маршрутизация уведомлений
  
## 🚀 Запуск проекта

### Предварительные требования
- Java 21
- Apache Kafka latest
- Maven 4.0
- Docker (опционально)

🏗️ Структура проекта
```text

src/
├── main/
│   ├── java/com/example/notification/
│   │   ├── config/          # Конфигурации Spring
│   │   ├── controller/      # Контроллеры
│   │   ├── service/         # Бизнес-логика
│   │   ├── kafka/           # Kafka компоненты
│   │   │   └── consumer/    # Consumer'ы сообщений
│   │   └── NotificationApplication.java # Точка входа
│   └── resources/
│       └── application.yml  # Конфигурации
└── test/                    # Тесты
```
🛠️ Разработка

Плагины:

    Lombok Plugin
    Kafka Tool
