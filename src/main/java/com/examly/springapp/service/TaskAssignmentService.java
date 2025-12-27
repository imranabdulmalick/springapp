package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import java.util.List;

public interface TaskAssignmentService {

    TaskAssignment saveAssignment(TaskAssignment assignment);

    List<TaskAssignment> getAllAssignments();

    List<TaskAssignment> getAssignmentsByUserId(Long userId);
}

