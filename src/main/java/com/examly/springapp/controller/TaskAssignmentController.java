package com.examly.springapp.controller;

import com.examly.springapp.model.TaskAssignment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {

    protected static final List<TaskAssignment> ASSIGNMENTS = new ArrayList<>();

    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAssignmentsByUser(@PathVariable Long userId) {

        List<TaskAssignment> result = new ArrayList<>();

        for (TaskAssignment ta : ASSIGNMENTS) {
            if (ta.getUser() != null &&
                ta.getUser().getId() != null &&
                ta.getUser().getId().equals(userId)) {
                result.add(ta);
            }
        }

        if (result.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No assignments found for user id: " + userId);
        }

        return ResponseEntity.ok(result);
    }
}
