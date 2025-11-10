package com.example.crud_app.service;

import com.example.crud_app.exception.ResourceNotFoundException;
import com.example.crud_app.model.Task;
import com.example.crud_app.repository.TaskRepository;
import org.springframework.stereotype.Service;
import com.example.crud_app.dto.TaskRequestDTO; 
import com.example.crud_app.dto.TaskResponseDTO;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service 
public class TaskService {

    private final TaskRepository taskRepository; 

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CREATE / UPDATE 
    public TaskResponseDTO saveTask(TaskRequestDTO dto) { 
        Task taskEntity = convertToEntity(dto);
        Task savedEntity = taskRepository.save(taskEntity);
        return convertToDto(savedEntity);
    }

    // 2. READ ALL
    public List<TaskResponseDTO> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream()
            .map(this::convertToDto) 
            .collect(Collectors.toList());
    }

    // READ by id
    public Optional<TaskResponseDTO> getTaskById(Long id) {
        Optional<Task> taskEntity = taskRepository.findById(id); 
        return taskEntity.map(this::convertToDto); 
    }

    public List<TaskResponseDTO> getTasksByCompletedStatus(boolean completed) {
        List<Task> tasks = taskRepository.findByCompleted(completed);
        
        return tasks.stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
    }

    // DELETE
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task not found for deletion with id: " + id);
        }
        taskRepository.deleteById(id);
    }

    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto) {
        Task existingTask = taskRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found for update with id: " + id)); 

        Task updatedEntity = updateEntityFromDto(existingTask, dto);
        
        Task savedEntity = taskRepository.save(updatedEntity);
        
        return convertToDto(savedEntity);
    }

    public Task convertToEntity(TaskRequestDTO dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setCompleted(dto.isCompleted());
        return task;
    }

    public TaskResponseDTO convertToDto(Task task) {
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId()); 
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setCompleted(task.isCompleted());
        return dto;
    }

    public Task updateEntityFromDto(Task existingTask, TaskRequestDTO dto) {
        existingTask.setTitle(dto.getTitle());
        existingTask.setDescription(dto.getDescription());
        existingTask.setCompleted(dto.isCompleted());
        return existingTask;
    }
}