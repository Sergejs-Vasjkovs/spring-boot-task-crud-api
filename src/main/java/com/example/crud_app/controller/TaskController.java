package com.example.crud_app.controller;

import com.example.crud_app.dto.TaskRequestDTO; 
import com.example.crud_app.dto.TaskResponseDTO; 
import com.example.crud_app.exception.ResourceNotFoundException;
import com.example.crud_app.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController 
@RequestMapping("/api/v1/tasks") 
public class TaskController {

    private final TaskService taskService; 

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // 1. CREATE
    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@Valid @RequestBody TaskRequestDTO taskDto) { 
        TaskResponseDTO savedDto = taskService.saveTask(taskDto);
        return new ResponseEntity<>(savedDto, HttpStatus.CREATED);
    }

    // 2. READ ALL 
    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks() {
        List<TaskResponseDTO> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(tasks); 
    }

    // 3. READ by id 
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id) {

        TaskResponseDTO taskDto = taskService.getTaskById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id)); 
        
        return ResponseEntity.ok(taskDto); 
    }

    // 4. UPDATE 
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable Long id, 
                                                      @Valid @RequestBody TaskRequestDTO taskDto) { 
        TaskResponseDTO updatedDto = taskService.updateTask(id, taskDto);
        return ResponseEntity.ok(updatedDto);
    }

    // 5. DELETE 
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
    }
    
    // GET /api/v1/tasks/status?completed=true
    @GetMapping("/status")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByStatus(@RequestParam boolean completed) {
        List<TaskResponseDTO> tasks = taskService.getTasksByCompletedStatus(completed);
        return ResponseEntity.ok(tasks);
    }
}