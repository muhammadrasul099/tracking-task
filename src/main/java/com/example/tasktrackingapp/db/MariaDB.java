package com.example.tasktrackingapp.db;

import com.example.tasktrackingapp.domain.Task;
import com.example.tasktrackingapp.domain.TaskList;
import com.example.tasktrackingapp.dto.TaskDto;
import com.example.tasktrackingapp.dto.TaskListDto;

import java.util.*;

public class MariaDB {
    private static MariaDB instance;
    private Map<UUID, TaskList> taskListsMap = new HashMap<>();

    private MariaDB() {
    }

    public static MariaDB getInstance() {
        if (instance == null) {
            instance = new MariaDB();
            return instance;
        }
        return instance;
    }

    public UUID createTaskList(TaskListDto taskListDTO) {
        TaskList taskList = new TaskList();
        taskList.setId(UUID.randomUUID());
        taskList.setTitle(taskListDTO.getTitle());
        taskList.setDescription(taskListDTO.getDescription());
        taskList.setTasks(new ArrayList<>());

        taskListsMap.put(taskList.getId(), taskList);
        return taskList.getId();
    }
    public List<TaskListDto> getTaskLists() {
        List<TaskListDto> taskListDtos = new ArrayList<>();
        for (UUID uuid : taskListsMap.keySet()) {
            TaskList taskList = taskListsMap.get(uuid);
            TaskListDto taskListDTO = new TaskListDto();
            taskListDTO.setTitle(taskList.getTitle());
            taskListDTO.setDescription(taskList.getDescription());
            taskListDtos.add(taskListDTO);
        }
        return taskListDtos;
    }

    public UUID updateTaskList(UUID id, TaskListDto taskListDTO) {
        TaskList taskList = taskListsMap.get(id);
        if (taskList !=null){
            taskList.setTitle(taskListDTO.getTitle());
            taskList.setDescription(taskListDTO.getDescription());
            return taskList.getId();
        }
    throw new RuntimeException("not found");
    }

    public UUID deleteTaskList(UUID id) {
        TaskList taskList = taskListsMap.get(id);
        if (taskList != null) {
            taskListsMap.remove(id);
            return id;
        }
        return null;
    }

    public List<Task> getTasks(UUID id) {
        return taskListsMap.get(id).getTasks();
    }

    public UUID createTask(TaskDto taskDto) {
        Task task =new Task();
        task.setId(UUID.randomUUID());
        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        task.setDueDate(taskDto.getDueDate());
        task.setTaskPriority(taskDto.getTaskPriority());

        TaskList taskList = taskListsMap.get(taskDto.getTaskListId());
        taskList.getTasks().add(task);
        
        return task.getId();
    }

    public UUID updateTask(UUID taskId, TaskDto taskDto) {
        for (UUID uuid : taskListsMap.keySet()) {
            TaskList taskList = taskListsMap.get(uuid);
            for (Task task : taskList.getTasks()){
                if(task.getId().equals(taskId)){
                    task.setTitle(taskDto.getTitle());
                    task.setDescription(taskDto.getDescription());
                    task.setDueDate(taskDto.getDueDate());
                    task.setTaskPriority(taskDto.getTaskPriority());
                    return task.getId();
                }
            }
        }
        throw new RuntimeException("Not found");
    }

    public UUID deleteTask(UUID taskId) {
        for (UUID uuid:taskListsMap.keySet()){
            TaskList taskList=taskListsMap.get(uuid);
            for (Task task:taskList.getTasks()){
                if(task.getId().equals(taskId)){
                    taskList.getTasks().remove(task);
                    return taskId;
                }
            }
        }
        throw new RuntimeException("Not found");
    }
}
