# Notification Microservice (Spring Boot + Kafka)

Микросервис для обработки и отправки уведомлений через Kafka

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
│   │   ├── controller/      # REST контроллеры
│   │   ├── service/         # Бизнес-логика
│   │   ├── kafka/           # Kafka компоненты
│   │   │   ├── consumer/    # Consumer'ы сообщений
│   │   │   └── producer/    # Producer'ы сообщений
│   │   ├── model/           # DTO и Entity
│   │   └── NotificationApplication.java
│   └── resources/
│       ├── application.yml  # Конфигурации
│       └── templates/       # Шаблоны писем
└── test/                    # Тесты
```
🛠️ Разработка

Плагины:

    Lombok Plugin
    Kafka Tool
