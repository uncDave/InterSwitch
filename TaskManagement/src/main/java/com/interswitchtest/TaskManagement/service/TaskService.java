package com.interswitchtest.TaskManagement.service;

import com.interswitchtest.TaskManagement.dto.CreateTaskDto;
import com.interswitchtest.TaskManagement.dto.UpdateTaskRequest;
import com.interswitchtest.TaskManagement.dto.response.Response;
import com.interswitchtest.TaskManagement.entities.Task;

import java.util.List;

public interface TaskService {
    Task createTask(CreateTaskDto createTaskDto);
    void deleteTask(Long taskId);
    Response updateTask(UpdateTaskRequest request);
    List<Task> findAllTask();
    Task findTaskById(Long id);
}
