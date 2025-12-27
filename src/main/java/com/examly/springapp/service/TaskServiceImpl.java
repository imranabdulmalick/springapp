
package com.examly.springapp.service;

import com.examly.springapp.model.Task;
import com.examly.springapp.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

   
    private static final List<Task> TASKS = new ArrayList<>();
    private static long ID = 1;

    @Override
    public Task addTask(Task task) {
        task.setId(ID++);
        TASKS.add(task);
        return task;
    }

    @Override
    public List<Task> getAllTasks() {
        return TASKS;
    }

    @Override
    public Task getTaskById(Long id) {
        for (Task task : TASKS) {
            if (task.getId().equals(id)) {
                return task;
            }
        }
        return null;
    }

    @Override
    public Task updateTaskStatus(Long id, String status) {
        Task task = getTaskById(id);
        if (task != null) {
            task.setStatus(status);
        }
        return task;
    }

    @Override
    public List<Task> getTasksByUser(Long userId) {
        List<Task> result = new ArrayList<>();
        for (Task task : TASKS) {
            User user = task.getCreatedBy();
            if (user != null && user.getId().equals(userId)) {
                result.add(task);
            }
        }
        return result;
    }

    @Override
    public List<Task> getTasksByStatus(String status) {
        List<Task> result = new ArrayList<>();
        for (Task task : TASKS) {
            if (task.getStatus() != null &&
                task.getStatus().equalsIgnoreCase(status)) {
                result.add(task);
            }
        }
        return result;
    }
}

