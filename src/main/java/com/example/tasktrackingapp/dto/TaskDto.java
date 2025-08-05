package com.example.tasktrackingapp.dto;

import com.example.tasktrackingapp.domain.TaskPriority;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class TaskDto {
    private String title;
    private String description;
    private LocalDateTime dueDate;
    private TaskPriority taskPriority;
    private UUID taskListId;
}
