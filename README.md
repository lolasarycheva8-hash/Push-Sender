# Push-Sender для NMedia

Отдельное Kotlin/JVM-приложение для отправки тестового data-сообщения
`NEW_POST` через Firebase Cloud Messaging.

## Требования

- JDK 17
- Maven
- Android-приложение NMedia, зарегистрированное в том же Firebase-проекте
- локальный JSON-ключ служебного аккаунта Firebase
- FCM registration token запущенного Android-приложения

## Безопасность

Никогда не добавляйте в Git:

- JSON-ключ служебного аккаунта;
- `google-services.json`;
- FCM registration token;
- содержимое переменных окружения.

Проект получает ключ и токен только через переменные окружения.

## Локальная настройка

1. В Firebase Console откройте **Project settings → Service accounts**.
2. Сгенерируйте новый приватный ключ и сохраните JSON только локально.
3. В Android Studio откройте **Run → Edit Configurations**.
4. Создайте конфигурацию Maven с командой:

   ```text
   exec:java
   ```

5. Добавьте переменные окружения:

   ```text
   GOOGLE_APPLICATION_CREDENTIALS=/полный/путь/к/ключу.json
   FCM_TOKEN=токен_устройства
   PUSH_ACTION=NEW_POST
   PUSH_USER_ID=1
   PUSH_USER_NAME=Нетология
   PUSH_POST_ID=1
   PUSH_POST_CONTENT=Первая строка\nВторая строка\nТретья строка
   ```

6. Запустите Maven-конфигурацию. В консоли появится идентификатор
   отправленного сообщения, а на эмуляторе — уведомление.

## Проверка неизвестного action

В конфигурации запуска временно замените:

```text
PUSH_ACTION=SOMETHING_UNKNOWN
```

Сообщение будет доставлено, но NMedia должно только записать предупреждение
`Неизвестный action проигнорирован` в Logcat и не показывать уведомление.

## Тесты

```shell
mvn test
```

Тесты и GitHub Actions не требуют Firebase-ключа или FCM-токена.