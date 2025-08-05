package com.example.tasktrackingapp.domain;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class Task {
    private UUID id;
    private String title;
    private String description;
    private LocalDateTime dueDate;
    private TaskPriority taskPriority;

}
