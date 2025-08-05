package com.example.tasktrackingapp.domain;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data

public class TaskList {
    private UUID id;
    private String title;
    private String description;
    private List<Task> tasks;
}
