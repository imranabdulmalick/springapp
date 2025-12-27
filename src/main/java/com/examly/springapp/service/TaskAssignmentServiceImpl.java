package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskAssignmentServiceImpl implements TaskAssignmentService {


    private static final List<TaskAssignment> ASSIGNMENTS = new ArrayList<>();
    private static long ID = 1;

    @Override
    public TaskAssignment saveAssignment(TaskAssignment assignment) {
        assignment.setId(ID++);
        ASSIGNMENTS.add(assignment);
        return assignment;
    }

    @Override
    public List<TaskAssignment> getAllAssignments() {
        return ASSIGNMENTS;
    }

    @Override
    public List<TaskAssignment> getAssignmentsByUserId(Long userId) {
        List<TaskAssignment> result = new ArrayList<>();
        for (TaskAssignment assignment : ASSIGNMENTS) {
            if (assignment.getUser() != null &&
                assignment.getUser().getId() != null &&
                assignment.getUser().getId().equals(userId)) {
                result.add(assignment);
            }
        }
        return result;
    }
}

