package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import java.util.List;

public interface TaskStatusLogService {

    TaskStatusLog addLog(TaskStatusLog log);

    List<TaskStatusLog> getAllLogs();

    TaskStatusLog getLogById(Long id);

    List<TaskStatusLog> getLogsByTask(Long taskId);

    List<TaskStatusLog> getLogsByOldStatus(String oldStatus);
}

