package com.example.crud_app.service;

import com.example.crud_app.dto.TaskRequestDTO;
import com.example.crud_app.dto.TaskResponseDTO;
import com.example.crud_app.model.Task;
import com.example.crud_app.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock 
    private TaskRepository taskRepository;

    @InjectMocks 
    private TaskService taskService;

    private Task testTask;

    @BeforeEach
    void setUp() {
        testTask = new Task();
        testTask.setId(1L);
        testTask.setTitle("Test Title");
        testTask.setDescription("Test Description");
        testTask.setCompleted(false);
    }

    @Test
    @SuppressWarnings("null")
    void saveTask_shouldReturnSavedTask() {
        when(taskRepository.save(any())).thenReturn(testTask);

        TaskRequestDTO requestDto = new TaskRequestDTO();
        requestDto.setTitle("New Task");
        requestDto.setDescription("New Description");
        requestDto.setCompleted(false);
        
        TaskResponseDTO created = taskService.saveTask(requestDto);
       
        assertNotNull(created);
        assertEquals(1L, created.getId());
        assertEquals("Test Title", created.getTitle());
        
        verify(taskRepository, times(1)).save(any());
    }

    @Test
    void getTaskById_shouldReturnTask() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(testTask));

        Optional<TaskResponseDTO> found = taskService.getTaskById(1L);

        assertTrue(found.isPresent());
        assertEquals(testTask.getTitle(), found.get().getTitle());
        
        verify(taskRepository, times(1)).findById(1L);
    }
}

