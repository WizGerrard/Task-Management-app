package com.example.taskbuddy.service;

import com.example.taskbuddy.model.Task;
import com.example.taskbuddy.model.TaskStatus;
import com.example.taskbuddy.model.User;
import com.example.taskbuddy.repository.TaskRepository;
import com.example.taskbuddy.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<Task> getTasksForUser(String email) {
        return taskRepository.findByUser(getUser(email));
    }

    public Task createTask(String email, String title, String description) {
        Task task = Task.builder()
                .title(title)
                .description(description)
                .status(TaskStatus.TODO)
                .user(getUser(email))
                .build();
        return taskRepository.save(task);
    }

    public Task updateStatus(String email, Long taskId, TaskStatus status) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        if (!task.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Not your task");
        }
        task.setStatus(status);
        return taskRepository.save(task);
    }

    public void deleteTask(String email, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        if (!task.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Not your task");
        }
        taskRepository.delete(task);
    }
}
