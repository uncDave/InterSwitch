package com.interswitchtest.TaskManagement.service.impl;

import com.interswitchtest.TaskManagement.dto.CreateTaskDto;
import com.interswitchtest.TaskManagement.dto.UpdateTaskRequest;
import com.interswitchtest.TaskManagement.dto.response.Response;
import com.interswitchtest.TaskManagement.entities.Task;
import com.interswitchtest.TaskManagement.enums.Status;
import com.interswitchtest.TaskManagement.repositories.TaskRepository;
import com.interswitchtest.TaskManagement.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskImpl implements TaskService {
    private final TaskRepository taskRepository;

    @Override
    public Task createTask(CreateTaskDto createTaskDto) {
        try {
            //implement a method to generate unique code

            Task newTask = Task.builder().code("12344")
                    .title(createTaskDto.getTitle())
                    .description(createTaskDto.getDescription())
                    .assignedDate(LocalDateTime.now())
                    .status(Status.PENDING.toString())
                    .assigneeId(5L)
                    .creatorId(4L)
                    .build();

            taskRepository.save(newTask);

            return newTask;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteTask(Long taskId) {
        try {
            Optional<Task> byId = taskRepository.findById(taskId);
            if (byId.isPresent()){
                Task task = byId.get();

                taskRepository.delete(task);
            }

            //task not found
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Response updateTask(UpdateTaskRequest request) {
        try {
            Optional<Task> byId = taskRepository.findById(request.getTaskId());
            if (byId.isPresent()) {
                Task task = byId.get();

                task.setDescription(request.getDescription());
                task.setStatus(Status.IN_PROGRESS.toString());

                taskRepository.save(task);



            }

            return Response.builder().message("task not found").build();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Task> findAllTask() {
        try {

            //implement Pagination
            return taskRepository.findAll();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Task findTaskById(Long id) {
        try {
            Optional<Task> byId = taskRepository.findById(id);
            return byId.orElse(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
