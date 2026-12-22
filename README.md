# Spring Boot ToDo App

A small full-stack task manager built with Spring Boot, Spring Data JPA, Thymeleaf and Bootstrap 5. Add tasks, mark them done, and delete them. Data is stored in MySQL.

![Screenshot of the ToDo app](docs/screenshot.png)

> Screenshot placeholder: save a capture of the running app as `docs/screenshot.png`.

## Features

- Add tasks from a single input form
- Mark a task done or undo it (completed tasks are shown with a strikethrough)
- Delete tasks
- Input validation: titles must not be blank and are limited to 100 characters, with inline error messages
- State-changing actions use POST, and unknown task ids return 404
- Database credentials come from environment variables, never from the repository
- Controller tests that run on an in-memory H2 database, so no MySQL is needed to build

## Tech stack

| Layer    | Technology                                |
|----------|-------------------------------------------|
| Backend  | Java 17, Spring Boot 4, Spring Data JPA   |
| Frontend | Thymeleaf, Bootstrap 5                    |
| Database | MySQL (runtime), H2 (tests)               |
| Build    | Maven                                     |

## Project structure

```
src/main/java/com/app/todoapp
├── controller/   TaskController (MVC endpoints), HomeController
├── models/       Task JPA entity
├── repository/   TaskRepository (Spring Data JPA)
├── services/     TaskService (business logic)
└── web/          TaskForm (validated form object), TaskNotFoundException
```

## Environment variables

| Variable       | Default                                 | Description                         |
|----------------|-----------------------------------------|-------------------------------------|
| `DB_URL`       | `jdbc:mysql://localhost:3306/todo-app`  | JDBC URL of the MySQL database      |
| `DB_USERNAME`  | `root`                                  | Database user                       |
| `DB_PASSWORD`  | *(empty)*                               | Database password                   |
| `JPA_DDL_AUTO` | `update`                                | Hibernate schema strategy           |
| `PORT`         | `8080`                                  | HTTP port                           |

Copy `.env.example` to `.env` and fill in your own values. `.env` is git-ignored.

## How to run

### Prerequisites

- Java 17+
- A MySQL 8 server with a `todo-app` database (`CREATE DATABASE \`todo-app\`;`)

### Locally

```bash
git clone https://github.com/naveenvashist27/spring-boot-todo-app.git
cd spring-boot-todo-app

# Linux / macOS
export DB_USERNAME=root
export DB_PASSWORD=your-password
./mvnw spring-boot:run

# Windows PowerShell
$env:DB_USERNAME="root"; $env:DB_PASSWORD="your-password"; .\mvnw spring-boot:run
```

Then open http://localhost:8080.

### With Docker

```bash
docker build -t todo-app .
docker run --rm -p 8080:8080 \
  -e DB_URL=jdbc:mysql://host.docker.internal:3306/todo-app \
  -e DB_USERNAME=root \
  -e DB_PASSWORD=your-password \
  todo-app
```

### Tests

```bash
./mvnw verify
```

Tests use the `test` profile (`src/test/resources/application-test.properties`) with an in-memory H2 database.

## Endpoints

| Method | Path                  | Description              |
|--------|-----------------------|--------------------------|
| GET    | `/`                   | Redirects to `/tasks`    |
| GET    | `/tasks`              | List tasks               |
| POST   | `/tasks`              | Create a task (`title`)  |
| POST   | `/tasks/{id}/toggle`  | Mark done / undo         |
| POST   | `/tasks/{id}/delete`  | Delete a task            |
