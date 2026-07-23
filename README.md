# Spring Boot ToDo Application

A dynamic, full-stack ToDo application built using Spring Boot, Spring Data JPA, and Thymeleaf. This application allows users to manage their daily tasks with an interactive user interface powered by Bootstrap.

## 🚀 Features

- **Add Tasks**: Quickly create new tasks using an intuitive input form.
- **Toggle Status**: Instantly cross out completed tasks with a dynamic strikethrough effect (`line-through` CSS injection via Thymeleaf logic).
- **Delete Tasks**: Remove tasks seamlessly from the database tracking list.
- **Persistent Storage**: All tasks are managed dynamically via a database layer using Spring Data JPA.

## 🛠️ Tech Stack

- **Backend**: Java, Spring Boot (Spring Web, Spring Data JPA)
- **Frontend**: Thymeleaf, HTML5, CSS3, Bootstrap 5
- **Database**: H2 / MySQL (Configured via `application.properties`)

## 🏗️ Architecture & Code Breakdown

The application follows the classic Model-View-Controller (MVC) design pattern:

### 1. Database Layer (Repository)
Utilizes `JpaRepository` to handle data operations automatically without manual SQL queries:
```java
public interface TaskRepository extends JpaRepository<Task, Long> {}
```

### 2. Business Logic Layer (Service)
Handles state updates like the custom `toggleTask` mechanism that flips completion statuses safely:
```java
public void toggleTask(Long id) {
    Task task = taskRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid task id"));
    task.setCompleted(!task.isCompleted());
    taskRepository.save(task);
}
```

### 3. Dynamic UI Render (Thymeleaf)
Appends visual indicators like the grey strikethrough class on conditional property values:
```html
th:classappend="\${task.completed} ? 'text-strikethrough'"
```

## 📋 How to Run the Project Locally

### Prerequisites
- Java 17 or higher installed
- Maven installed (or use the included wrapper `./mvnw`)

### Steps
1. **Clone the repository:**
   ```bash
   git clone https://github.com
   ```
2. **Navigate into the directory:**
   ```bash
   cd spring-boot-todo-app
   ```
3. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```
4. **Open in browser:**
   Go to `http://localhost:8080` to interact with your application!
