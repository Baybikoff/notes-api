# Notes API

Минимальный REST API для заметок на **Java 21** и **Spring Boot 3.2**. Демонстрирует типичный backend: CRUD, JPA, валидация, обработка ошибок.

## Стек

- Java 21
- Spring Boot 3.2 (Web, Data JPA, Validation)
- H2 (in-memory)
- Lombok
- JUnit 5, MockMvc

## API

| Метод   | Путь         | Описание                    |
|--------|---------------|-----------------------------|
| GET    | /api/notes    | Список заметок (?search=)   |
| GET    | /api/notes/:id| Заметка по id               |
| POST   | /api/notes    | Создать заметку             |
| PUT    | /api/notes/:id| Обновить заметку            |
| DELETE | /api/notes/:id| Удалить заметку             |

Тело запроса (POST/PUT):

```json
{
  "title": "Заголовок",
  "body": "Текст заметки"
}
```

## Запуск

```bash
git clone https://github.com/YOUR_USERNAME/notes-api.git
cd notes-api

# Сборка и запуск
./mvnw spring-boot:run
# или
mvn spring-boot:run
```

Приложение доступно на `http://localhost:8080`. H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:notesdb`, user: `sa`, password пустой).

## Тесты

```bash
./mvnw test
# или
mvn test
```

## Структура

```
src/main/java/io/github/baybikoff/notes/
├── NotesApplication.java
├── model/Note.java
├── repository/NoteRepository.java
└── web/
    ├── NoteController.java
    └── GlobalExceptionHandler.java
```

## Лицензия

MIT
