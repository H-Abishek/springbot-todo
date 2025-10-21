package com.example.todo_applicction.Repository;

import com.example.todo_applicction.Entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
