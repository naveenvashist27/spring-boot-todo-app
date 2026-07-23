package com.app.todoapp.repository;

import com.app.todoapp.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;


//You extend JpaRepository because it instantly gives your interface a complete set of pre-written database operations without you having to write any SQL queries or code.
public interface TaskRepository extends JpaRepository<Task, Long> {
//    Task is entity for which we require repository & long is the data type of primary key (id here)
}
