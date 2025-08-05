package com.example.tasktrackingapp.controller;

import com.example.tasktrackingapp.db.MariaDB;
import com.example.tasktrackingapp.dto.TaskListDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class TaskListController {

    @GetMapping("task-list")
    public List<TaskListDto> getTaskList() {
        MariaDB db = MariaDB.getInstance();
        return db.getTaskLists();
    }

    @PostMapping("task-list")
    public UUID createTaskList(@RequestBody TaskListDto taskListDTO){
        MariaDB db= MariaDB.getInstance();
        return db.createTaskList(taskListDTO);
    }
    @PutMapping("task-list/{id}")
    public UUID updateTaskList(@PathVariable UUID id, @RequestBody TaskListDto taskListDTO){
        MariaDB db= MariaDB.getInstance();
        return db.updateTaskList(id, taskListDTO);
    }
    @DeleteMapping("task-list/{id}")
    public UUID deleteTaskList(@PathVariable UUID id){
        MariaDB db= MariaDB.getInstance();
        return db.deleteTaskList(id);
    }
}
