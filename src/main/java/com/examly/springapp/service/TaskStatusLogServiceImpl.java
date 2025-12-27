package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {

  
    private static final List<TaskStatusLog> LOGS = new ArrayList<>();
    private static long ID = 1;

    @Override
    public TaskStatusLog addLog(TaskStatusLog log) {
        log.setId(ID++);
        LOGS.add(log);
        return log;
    }

    @Override
    public List<TaskStatusLog> getAllLogs() {
        return LOGS;
    }

    @Override
    public TaskStatusLog getLogById(Long id) {
        for (TaskStatusLog log : LOGS) {
            if (log.getId().equals(id)) {
                return log;
            }
        }
        return null;
    }

    @Override
    public List<TaskStatusLog> getLogsByTask(Long taskId) {
        List<TaskStatusLog> result = new ArrayList<>();
        for (TaskStatusLog log : LOGS) {
            if (log.getTask() != null &&
                log.getTask().getId() != null &&
                log.getTask().getId().equals(taskId)) {
                result.add(log);
            }
        }
        return result;
    }

    @Override
    public List<TaskStatusLog> getLogsByOldStatus(String oldStatus) {
        List<TaskStatusLog> result = new ArrayList<>();
        for (TaskStatusLog log : LOGS) {
            if (log.getOldStatus() != null &&
                log.getOldStatus().equalsIgnoreCase(oldStatus)) {
                result.add(log);
            }
        }
        return result;
    }
}

