package com.examly.springapp.controller;

import com.examly.springapp.model.TaskStatusLog;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

    protected static final List<TaskStatusLog> LOGS = new ArrayList<>();
    private static long ID = 1;

    
    @PostMapping
    public ResponseEntity<TaskStatusLog> addStatusLog(
            @RequestBody TaskStatusLog log) {

        log.setId(ID++);
        LOGS.add(log);
        return new ResponseEntity<>(log, HttpStatus.CREATED);
    }

    
    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllLogs() {
        return ResponseEntity.ok(LOGS);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getLogById(@PathVariable Long id) {
        for (TaskStatusLog log : LOGS) {
            if (log.getId().equals(id)) {
                return ResponseEntity.ok(log);
            }
        }
        return ResponseEntity.notFound().build();
    }

    
    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTask(
            @PathVariable Long taskId) {

        List<TaskStatusLog> result = new ArrayList<>();

        for (TaskStatusLog log : LOGS) {
            if (log.getTask() != null &&
                log.getTask().getId() != null &&
                log.getTask().getId().equals(taskId)) {
                result.add(log);
            }
        }

        return ResponseEntity.ok(result);
    }



@GetMapping("/old/{oldStatus}")
public ResponseEntity<?> getLogsByOldStatus(@PathVariable String oldStatus) {

List<TaskStatusLog> result = new ArrayList<>();

for (TaskStatusLog log : LOGS) {
if (log.getOldStatus() != null &&
log.getOldStatus().equalsIgnoreCase(oldStatus)) {
result.add(log);
}
}

if (result.isEmpty()) {
return ResponseEntity
.status(HttpStatus.NO_CONTENT)
.body("No logs found with oldStatus: " + oldStatus);
}

return ResponseEntity.ok(result);
}
}