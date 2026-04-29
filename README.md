# Yandex Advanced Code — шаблон проекта

Минимальный Maven-проект для секции Advanced Code в Яндексе.

## Стек

- Java 21
- Maven 3.8+
- JUnit 5.11
- Mockito 5.14
- AssertJ 3.26
- Awaitility 4.2 (для асинхронных тестов)

## Первый запуск

```bash
mvn clean test
```

Должно вывести `BUILD SUCCESS` и пройти все smoke-тесты.

## Структура

```
yandex-ac-template/
├── pom.xml
├── src/
│   ├── main/java/dev/zahaand/ac/
│   │   └── SmokeCounter.java
│   └── test/java/dev/zahaand/ac/
│       └── SmokeCounterTest.java    # эталон-cheatsheet
└── README.md
```

## Отключение AI в IntelliJ IDEA Ultimate

Любые AI-ассистенты на секции запрещены.

### Шаги (IntelliJ IDEA Ultimate 2024.3+)

1. **Создать `.noai` в корне проекта** (этот файл уже подскажет JetBrains AI Assistant отключиться):
   ```bash
   touch .noai
   ```

2. **Отключить JetBrains AI Assistant глобально:**
   - `Settings → Plugins → Installed`
   - найти `AI Assistant`, нажать `Disable`
   - `Apply` и **рестарт IDE**

3. **Отключить Full Line Code Completion** (ML-автодополнение от JetBrains):
   - `Settings → Editor → General → Code Completion`
   - снять галку `Full Line Suggestions` (или `Machine Learning-Assisted Completion`)

4. **Если установлены сторонние AI-плагины:**
   - GitHub Copilot → `Settings → Plugins` → Disable
   - Codeium, Tabnine, Cody, Continue → Disable
   - Любые плагины с пометкой "AI" → Disable

5. **Logout из всех AI-аккаунтов:**
   - `Help → My Account` (JetBrains AI)
   - Если был залогинен в Copilot — `View → Tool Windows → GitHub Copilot → Sign out`

### Проверка, что AI выключен

- Создай новый файл, начни печатать `public class Foo {` и нажми Enter — **не должно** появляться серых призрачных подсказок (ghost text) с целыми блоками кода.
- Стандартный автокомплит (Ctrl+Space на имя метода) **разрешён** — это не AI, это статический анализ.