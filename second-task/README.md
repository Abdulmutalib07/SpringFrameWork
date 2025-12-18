## Учёт студентов (Spring Boot + Spring Shell)

Небольшое консольное приложение на Spring Boot и Spring Shell для учёта студентов.

### Функциональность

- **Сущность студента**: `id`, `firstName`, `lastName`, `age`.
- **Хранение данных**: в памяти приложения (коллекция `Map`), без базы данных.
- **Команды консоли (Spring Shell)**:
  - **list / students / ls**: вывести всех студентов.
  - **add / add-student**: добавить нового студента.
  - **delete / del / remove**: удалить студента по `id`.
  - **clear / clear-all**: полностью очистить список студентов.
- **События**:
  - при создании студента выводится его информация;
  - при удалении выводится идентификатор удалённого студента.
- **Инициализация при старте**:
  - при старте приложения (по умолчанию) создаётся несколько тестовых студентов;
  - это поведение можно отключить через настройки.

### Требования

- **Java 17+**
- **Gradle Wrapper** уже в проекте (`./gradlew`).

### Запуск локально

- **Сборка и запуск через Gradle**:

```bash
./gradlew bootRun
```

После запуска откроется интерактивная консоль Spring Shell, где можно вводить команды.

- **Сборка jar и запуск через java**:

```bash
./gradlew bootJar
java -jar build/libs/skillbox-second-task-0.0.1-SNAPSHOT.jar
```

### Доступные команды Spring Shell

- **Показать всех студентов**:

```bash
list
```

или:

```bash
students
```

- **Добавить нового студента** (аргументы передаются позиционно: имя, фамилия, возраст):

```bash
add Иван Иванов 20
```

- **Удалить студента по идентификатору**:

```bash
delete 1
```

- **Очистить список студентов**:

```bash
clear
```

Для просмотра всех доступных команд и их описаний можно использовать стандартную команду Spring Shell:

```bash
help
```

### Инициализация студентов при старте

За создание тестовых студентов при старте отвечает свойство:

- **`app.create-students-on-startup`**

Оно определено в `application.properties` так:

```properties
app.create-students-on-startup=${CREATE_ON_STARTUP:true}
```

- **По умолчанию**: `true` (инициализация включена).
- Можно переопределить:
  - **локально через properties**:

    ```properties
    app.create-students-on-startup=false
    ```

  - **через переменную окружения**:

    ```bash
    export CREATE_ON_STARTUP=false
    ./gradlew bootRun
    ```

  - **через параметр при запуске jar**:

    ```bash
    java -jar build/libs/skillbox-second-task-0.0.1-SNAPSHOT.jar --app.create-students-on-startup=false
    ```

### Docker

В проекте есть `Dockerfile`, который собирает образ с приложением.

1. **Собрать jar**:

```bash
./gradlew bootJar
```

2. **Собрать Docker-образ**:

```bash
docker build -t student-app .
```

3. **Запустить контейнер**:

```bash
docker run -it --rm student-app
```

Контейнер запускается в интерактивном режиме (`-it`), чтобы можно было работать с консолью Spring Shell.

4. **Отключить инициализацию студентов в контейнере**:

```bash
docker run -it --rm -e CREATE_ON_STARTUP=false student-app
```

Переменная окружения `CREATE_ON_STARTUP` внутри контейнера переопределит свойство `app.create-students-on-startup`.



