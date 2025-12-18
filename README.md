# Clash Royale Betting API

API для сайта ставок на Clash Royale с JWT авторизацией и Swagger документацией.

## Настройка базы данных

### 1. Создайте базу данных PostgreSQL:

```sql
CREATE DATABASE clash_royale_betting;
```

### 2. Настройте подключение в `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/clash_royale_betting
spring.datasource.username=ваш_пользователь
spring.datasource.password=ваш_пароль
```

По умолчанию используется:
- URL: `jdbc:postgresql://localhost:5432/clash_royale_betting`
- Username: `postgres`
- Password: `postgres`

### 3. Hibernate автоматически создаст таблицы

При первом запуске приложения Hibernate автоматически создаст все таблицы на основе ваших Entity классов.

### 4. Тестовые данные

В файле `src/main/resources/data.sql` находятся SQL скрипты для заполнения таблиц тестовыми данными:
- 3 роли (USER, ADMIN, MODERATOR)
- 5 пользователей (admin, moderator, user1, user2, user3)
- 10 игроков Clash Royale
- 5 категорий матчей
- 4 турнира
- 7 матчей
- 6 ставок
- 8 транзакций

**Пароль для всех тестовых пользователей:** `password123`

Данные загружаются автоматически при запуске приложения.

## Роли в системе

В базе данных должны быть созданы следующие роли:

1. **USER** - Обычный пользователь (может делать ставки, просматривать матчи)
2. **ADMIN** - Администратор (полный доступ ко всем операциям)
3. **MODERATOR** - Модератор (может управлять матчами, турнирами, ставками, но не пользователями)

## Начальная настройка

### 1. Создайте роли в базе данных:

```sql
INSERT INTO roles (role_name) VALUES ('USER');
INSERT INTO roles (role_name) VALUES ('ADMIN');
INSERT INTO roles (role_name) VALUES ('MODERATOR');
```

### 2. Создайте первого администратора:

Используйте API регистрации, затем вручную обновите роль в базе данных:

```sql
UPDATE users SET role_id = (SELECT id_role FROM roles WHERE role_name = 'ADMIN') WHERE login = 'ваш_логин';
```

## Использование API

### Swagger UI

После запуска приложения откройте:
- http://localhost:8080/swagger-ui.html

### Авторизация

1. **Регистрация**: `POST /api/auth/register`
   ```json
   {
     "login": "user123",
     "password": "password123"
   }
   ```

2. **Вход**: `POST /api/auth/login`
   ```json
   {
     "login": "user123",
     "password": "password123"
   }
   ```

3. **Использование токена**: Добавьте заголовок в запросы:
   ```
   Authorization: Bearer <ваш_jwt_токен>
   ```

## Права доступа

### USER (Пользователь)
- Просмотр матчей, турниров, игроков
- Создание ставок
- Просмотр своих ставок и транзакций
- Создание транзакций (пополнение/вывод)

### MODERATOR (Модератор)
- Все права USER
- Создание/редактирование матчей
- Создание/редактирование турниров
- Создание/редактирование игроков
- Создание/редактирование категорий
- Просмотр всех ставок
- Изменение статуса ставок

### ADMIN (Администратор)
- Все права MODERATOR
- Управление пользователями
- Удаление любых сущностей
- Изменение баланса пользователей

## Endpoints

- `/api/auth/**` - Авторизация (публичный доступ)
- `/api/users/**` - Управление пользователями
- `/api/bets/**` - Управление ставками
- `/api/matches/**` - Управление матчами
- `/api/tournaments/**` - Управление турнирами
- `/api/players/**` - Управление игроками
- `/api/categories/**` - Управление категориями
- `/api/transactions/**` - Управление транзакциями

