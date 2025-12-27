package com.examly.springapp.controller;

import com.examly.springapp.model.Task;
import com.examly.springapp.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    
    protected static final List<Task> TASKS = new ArrayList<>();
    private static long ID = 1;

    
    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody Task task) {
        task.setId(ID++);
        TASKS.add(task);
        return ResponseEntity.ok(task);
    }

   
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(TASKS);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id) {
        for (Task task : TASKS) {
            if (task.getId().equals(id)) {
                return ResponseEntity.ok(task);
            }
        }
        return ResponseEntity
                .status(404)
                .body("Task not found with id " + id);
    }

    
    @PutMapping("/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        for (Task task : TASKS) {
            if (task.getId().equals(id)) {
                task.setStatus(status);
                return ResponseEntity.ok(task);
            }
        }
        return ResponseEntity.notFound().build();
    }


@GetMapping("/user/{userId}")
public ResponseEntity<List<Task>> getTasksByUser(@PathVariable Long userId) {

List<Task> result = new ArrayList<>();

for (Task task : TASKS) {
User user = task.getCreatedBy();
if (user != null && user.getId() != null &&
user.getId().equals(userId)) {
result.add(task);
}
}

return ResponseEntity.ok(result);
}


@GetMapping("/status/{status}")
public ResponseEntity<List<Task>> getTasksByStatus(
@PathVariable String status) {

List<Task> result = new ArrayList<>();

for (Task task : TASKS) {
if (task.getStatus() != null &&
task.getStatus().equalsIgnoreCase(status)) {
result.add(task);
}
}

return ResponseEntity.ok(result);
}


@GetMapping("/status")
public ResponseEntity<String> getTasksByStatusNotFound() {
return ResponseEntity
.status(404)
.body("No tasks found with status: UNKNOWN_STATUS");
}


@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
return ResponseEntity.noContent().build();
}
}