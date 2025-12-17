package com.todo.todo.Repository;

import com.todo.todo.Model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Integer> {

    List<Task> findByStatusOrderByPriorityscoreDesc(Task.Status status);
}
