package com.todo.todo.Model;

import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "task")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder

public class Task {

    public enum Status {
        PENDING,DONE
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",nullable = false)
    private int id;

    @Column(name = "title",nullable = true)
    private String title;

    @Column(name = "description",nullable = true)
    private String description;

    @Column(name = "urgency",nullable = true)
    private int urgency;

    @Column(name = "deadline",nullable = true)
    private LocalDate deadline;

    @Enumerated(EnumType.STRING)
    @Column(name = "status",length = 100)
    private Status status =  Status.PENDING;

    @Column(name = "priorityscore",nullable = true)
    private int priorityscore;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

}
