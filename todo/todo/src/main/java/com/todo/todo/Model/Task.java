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
    private Integer id;

    @Column(name = "title",nullable = false)
    private String title;

    @Column(name = "description",nullable = true)
    private String description;

    @Column(name = "urgency",nullable = false)
    private Integer urgency;

    @Column(name = "deadline",nullable = true)
    private LocalDate deadline;

    @Enumerated(EnumType.STRING)
    @Column(name = "status",length = 100)
    private Status status =  Status.PENDING;

    @Column(name = "priorityscore")
    private Integer priorityscore;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime created_at = LocalDateTime.now();

}
