package com.example.taskbuddy.controller;

import com.example.taskbuddy.model.Task;
import com.example.taskbuddy.model.TaskStatus;
import com.example.taskbuddy.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public List<Task> getTasks(Principal principal) {
        return taskService.getTasksForUser(principal.getName());
    }

    @PostMapping
    public Task createTask(Principal principal, @RequestBody Map<String, String> body) {
        return taskService.createTask(
                principal.getName(),
                body.get("title"),
                body.get("description")
        );
    }

    @PatchMapping("/{id}/status")
    public Task updateStatus(Principal principal,
                             @PathVariable Long id,
                             @RequestBody Map<String, String> body) {
        TaskStatus status = TaskStatus.valueOf(body.get("status"));
        return taskService.updateStatus(principal.getName(), id, status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(Principal principal, @PathVariable Long id) {
        taskService.deleteTask(principal.getName(), id);
        return ResponseEntity.noContent().build();
    }
}
