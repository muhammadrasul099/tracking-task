package com.example.tasktrackingapp.controller;

import com.example.tasktrackingapp.db.MariaDB;
import com.example.tasktrackingapp.domain.Task;
import com.example.tasktrackingapp.dto.TaskDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class TaskController {

    @GetMapping("tasks/{taskListId}")
    public List<Task> getTasks(@PathVariable UUID taskListId) {
        MariaDB db = MariaDB.getInstance();
        return db.getTasks(taskListId);
    }
    @PostMapping("tasks")
    public UUID createTask(@RequestBody TaskDto taskDto){
        MariaDB db=MariaDB.getInstance();
        return  db.createTask(taskDto);
    }
    @PutMapping("tasks/{taskId}")
    public UUID updateTask(@PathVariable UUID taskId, @RequestBody TaskDto taskDto){
        MariaDB db= MariaDB.getInstance();
        return db.updateTask(taskId, taskDto);
    }
    @DeleteMapping("tasks/{taskId}")
    public UUID deleteTask(@PathVariable UUID taskId){
        MariaDB db=MariaDB.getInstance();
        return db.deleteTask(taskId);
    }
}
