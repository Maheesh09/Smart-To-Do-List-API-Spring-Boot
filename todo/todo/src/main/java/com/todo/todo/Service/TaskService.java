package com.todo.todo.Service;


import com.todo.todo.Model.Task;
import com.todo.todo.Repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public Task createTask(Task task) {
        task.setStatus(Task.Status.PENDING);
        task.setPriorityscore(calculatePriority(task));
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public List<Task> getSmartTasks(){
        return taskRepository.findByStatusOrderByPriorityscoreDesc(Task.Status.PENDING);
    }

    public Task markAsDone(int id){
        Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));

        task.setStatus(Task.Status.DONE);
        task.setPriorityscore(0);

        return taskRepository.save(task);
    }

    private int calculatePriority(Task task) {
        if(task.getStatus() == Task.Status.DONE){
            return 0;
        }

        long daysRemaining = ChronoUnit.DAYS.between(LocalDate.now(),task.getDeadline());

        if(daysRemaining <= 0){
            daysRemaining = 1;
        }
        return  (task.getUrgency() * 10) + (int) (100/daysRemaining);

    }

}
