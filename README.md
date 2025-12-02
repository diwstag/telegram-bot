# Dilyara Telegram Bot

Telegram бот, написанный на Kotlin с использованием библиотеки TelegramBots и Maven для сборки.

## Быстрый старт

1. Убедитесь, что у вас установлены Java 21+ и Maven
2. Получите токен бота от [BotFather](https://t.me/BotFather)
3. Соберите проект используя скрипт: `./build.sh clean package`
   - Или вручную установите JAVA_HOME: `export JAVA_HOME=$(/usr/libexec/java_home -v 21) && mvn clean package`
4. Запустите бота: `BOT_TOKEN="ваш_токен" java -jar target/dilyara-bot-1.0-SNAPSHOT.jar`

Или используйте Docker:
```bash
BOT_TOKEN="ваш_токен" docker-compose up -d
```

## Требования

- Java 21 или выше (рекомендуется Java 21)
- Maven 3.6 или выше
- Токен бота от [BotFather](https://t.me/BotFather)

## Установка и сборка

### Локальная сборка

1. Клонируйте репозиторий (если нужно):
```bash
git clone <repository-url>
cd dilyara-bot
```

2. Соберите проект используя скрипт (рекомендуется):
```bash
./build.sh clean package
```

Или вручную установите JAVA_HOME на Java 21:
```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
mvn clean package
```

**Важно**: Проект требует Java 21 для компиляции. Если у вас установлена Java 25, используйте скрипт `build.sh`, который автоматически выберет правильную версию.

Это создаст исполняемый JAR файл в директории `target/dilyara-bot-1.0-SNAPSHOT.jar`.

## Запуск

### Локальный запуск

Установите переменную окружения `BOT_TOKEN` с токеном вашего бота:

```bash
export BOT_TOKEN="ваш_токен_от_BotFather"
java -jar target/dilyara-bot-1.0-SNAPSHOT.jar
```

**Примечание**: Убедитесь, что используете Java 21 или выше. Проверить версию можно командой `java -version`.

Или в одной команде:

```bash
BOT_TOKEN="ваш_токен_от_BotFather" java -jar target/dilyara-bot-1.0-SNAPSHOT.jar
```

### Запуск через Maven

```bash
BOT_TOKEN="ваш_токен_от_BotFather" mvn exec:java -Dexec.mainClass="com.dilyara.bot.DilyaraBotApplication"
```

## Развертывание

### Docker

1. Соберите Docker образ:
```bash
docker build -t dilyara-bot .
```

2. Запустите контейнер:
```bash
docker run -d --name dilyara-bot -e BOT_TOKEN="ваш_токен_от_BotFather" dilyara-bot
```

Или используйте docker-compose (см. ниже).

### Docker Compose

Создайте файл `docker-compose.yml`:

```yaml
version: '3.8'

services:
  bot:
    build: .
    container_name: dilyara-bot
    environment:
      - BOT_TOKEN=${BOT_TOKEN}
    restart: unless-stopped
```

Запустите:
```bash
BOT_TOKEN="ваш_токен_от_BotFather" docker-compose up -d
```

## Тестирование

Запустите тесты используя скрипт:

```bash
./build.sh test
```

Или вручную:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
mvn test
```

Для более подробного вывода:

```bash
./build.sh test -X
```

## Команды бота

- `/start` - Начать работу с ботом
- `/help` - Показать список доступных команд
- `/echo <текст>` - Повторить ваш текст

## Структура проекта

```
dilyara-bot/
├── src/
│   ├── main/
│   │   └── kotlin/
│   │       └── com/
│   │           └── dilyara/
│   │               └── bot/
│   │                   ├── DilyaraBotApplication.kt  # Точка входа
│   │                   ├── config/
│   │                   │   └── BotConfig.kt         # Конфигурация
│   │                   └── handlers/
│   │                       └── DilyaraBot.kt        # Основная логика бота
│   └── test/
│       └── kotlin/
│           └── com/
│               └── dilyara/
│                   └── bot/
│                       └── ...                      # Тесты
├── pom.xml                                           # Maven конфигурация
├── Dockerfile                                        # Docker образ
└── README.md                                         # Документация
```

## Разработка

### Добавление новых команд

Отредактируйте файл `src/main/kotlin/com/dilyara/bot/handlers/DilyaraBot.kt` и добавьте новые обработчики в метод `onUpdateReceived`.

### Логирование

Проект использует SLF4J с Logback для логирования. Логи выводятся в консоль.

## Безопасность

⚠️ **Важно**: Никогда не коммитьте токен бота в репозиторий! Используйте переменные окружения или секреты вашей платформы развертывания.

## Лицензия

Этот проект создан для личного использования.

