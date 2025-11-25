package com.interswitchtest.TaskManagement.controller;

import com.interswitchtest.TaskManagement.dto.CreateTaskDto;
import com.interswitchtest.TaskManagement.dto.UpdateTaskRequest;
import com.interswitchtest.TaskManagement.dto.response.Response;
import com.interswitchtest.TaskManagement.entities.Task;
import com.interswitchtest.TaskManagement.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/create")
    public ResponseEntity<?> create (@RequestBody CreateTaskDto createTaskDto){
        Task task = taskService.createTask(createTaskDto);

        return ResponseEntity.ok(task);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllTask (){
        List<Task> allTask = taskService.findAllTask();
        return ResponseEntity.ok(allTask);
    }

    @PatchMapping("/update")
    public ResponseEntity<?> updateTask (UpdateTaskRequest updateTaskRequest){
        Response response = taskService.updateTask(updateTaskRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById (@PathVariable long id){
        Task taskById = taskService.findTaskById(id);
        return ResponseEntity.ok(taskById);

    }

    @GetMapping("/delete/{id}")
    public void deleteTask (@PathVariable long id){
         taskService.deleteTask(id);

    }

}
