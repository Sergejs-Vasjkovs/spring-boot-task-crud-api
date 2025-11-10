package com.example.crud_app.dto;

import lombok.Data; 

@Data
public class TaskResponseDTO {
    
    private Long id;
    
    private String title; 
    private String description;
    private boolean completed;
}