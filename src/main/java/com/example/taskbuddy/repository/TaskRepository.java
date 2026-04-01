package com.example.taskbuddy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.taskbuddy.model.Task;
import com.example.taskbuddy.model.User;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);
}