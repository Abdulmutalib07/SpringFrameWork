# Contact List Application

Веб-приложение для управления списком контактов, разработанное с использованием Spring MVC, Spring JDBC (JdbcTemplate) и Thymeleaf.

## Описание

Приложение позволяет создавать, просматривать, редактировать и удалять контакты через веб-интерфейс. Каждый контакт содержит следующие поля:
- ID (генерируется автоматически)
- Имя (First Name)
- Фамилия (Last Name)
- Email
- Телефон (Phone)

## Требования

- Java 17 или выше
- Docker и Docker Compose
- Gradle (или используйте Gradle Wrapper, включенный в проект)

## Настройка и запуск

### 1. Запуск базы данных

База данных PostgreSQL настраивается и запускается через Docker Compose:

```bash
cd docker
docker-compose up -d
```

Это создаст контейнер PostgreSQL с следующими настройками по умолчанию:
- Порт: 5432
- Пользователь: postgres
- Пароль: postgres
- База данных: contacts
- Схема: contacts_schema
- Таблица: contacts_schema.contact

Таблица создается автоматически при первом запуске через скрипт инициализации `docker/init.sql`.

### 2. Настройка приложения

Настройки подключения к базе данных находятся в файле `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/contacts
    username: postgres
    password: postgres
    driver-class-name: org.postgresql.Driver
```

Вы можете изменить эти настройки при необходимости:
- `url`: URL подключения к базе данных
- `username`: Имя пользователя базы данных
- `password`: Пароль базы данных

### 3. Запуск приложения

Используйте Gradle Wrapper для запуска приложения:

```bash
./gradlew bootRun
```

Или на Windows:

```bash
gradlew.bat bootRun
```

Приложение будет доступно по адресу: http://localhost:8080

### 4. Остановка базы данных

Для остановки базы данных выполните:

```bash
cd docker
docker-compose down
```

Для полного удаления контейнера и данных:

```bash
cd docker
docker-compose down -v
```

## Использование приложения

### Основные команды и URL

После запуска приложения доступны следующие маршруты:

- **GET /contacts** - Просмотр списка всех контактов
- **GET /contacts/add** - Отображение формы для добавления нового контакта
- **POST /contacts/add** - Сохранение нового контакта
- **GET /contacts/edit/{id}** - Отображение формы для редактирования контакта с указанным ID
- **POST /contacts/edit/{id}** - Обновление контакта с указанным ID
- **GET /contacts/delete/{id}** - Удаление контакта с указанным ID

### Работа с интерфейсом

1. **Просмотр контактов**: Откройте главную страницу http://localhost:8080/contacts для просмотра всех контактов в таблице.

2. **Добавление контакта**: 
   - Нажмите на кнопку "Add New Contact" на странице списка контактов
   - Заполните форму (ID не требуется, он генерируется автоматически)
   - Нажмите "Save"

3. **Редактирование контакта**:
   - На странице списка контактов нажмите "Edit" рядом с нужным контактом
   - Измените необходимые поля (ID изменять нельзя)
   - Нажмите "Save"

4. **Удаление контакта**:
   - На странице списка контактов нажмите "Delete" рядом с нужным контактом
   - Подтвердите удаление в диалоговом окне

## Технические детали

### Архитектура

- **Controller** (`ContactController`): Обрабатывает HTTP-запросы и управляет навигацией
- **Service** (`ContactService`): Реализует бизнес-логику и работу с базой данных через JdbcTemplate
- **Entity** (`Contact`): Модель данных контакта с использованием Lombok

### База данных

Используется PostgreSQL с следующей структурой таблицы:

```sql
CREATE TABLE contacts_schema.contact (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(255) NOT NULL
);
```

### Технологии

- Spring Boot 3.1.1
- Spring MVC
- Spring JDBC (JdbcTemplate)
- Thymeleaf (шаблонизатор)
- PostgreSQL
- Lombok (для генерации геттеров, сеттеров и т.д.)
- Docker & Docker Compose

## Примечания

- ID контакта генерируется автоматически базой данных и не отображается в форме создания
- При редактировании ID сохраняется и не может быть изменен
- Форма создания и редактирования контакта единая (один HTML-файл)

