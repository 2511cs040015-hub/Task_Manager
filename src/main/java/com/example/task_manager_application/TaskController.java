package com.example.task_manager_application;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    
    private List<Task> tasks = Arrays.asList(
        new Task(1L,"Learn spring Boot","Watch tutorials and code along",false),
            new Task(2L,"Build a project","Create a task manager app",false),
            new Task(3L,"Deploy to cloud","put it on the internet",false)
            );
    

    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
       for(Task task : tasks){
        if (task.getId().equals(id)){
            return task;
        }
       }
       return null;
    }


    @PostMapping
    public Task createTask(@RequestBody Task newTask) {
        System.out.println("Received task: " + newTask.getTitle()); 
        System.out.println("Received task: " + newTask.getDescription());
        System.out.println("Received task: " + newTask.isCompleted());
        newTask.setId((long) (tasks.size() + 1));
        tasks.add(newTask);
        return newTask;
    }
}