package com.todo.todo.Controller;


import com.todo.todo.Model.Task;
import com.todo.todo.Service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor

public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/priority")
    public List<Task> getSmartTasks() {
        return taskService.getSmartTasks();
    }

    @PatchMapping("/{id}/done")
    public Task markTaskAsDone(@PathVariable int id){
        return taskService.markAsDone(id);
    }

}
