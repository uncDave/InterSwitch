package com.interswitchtest.TaskManagement.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Task implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(unique = true)
    private String code;
    private String description;
    private String status;
    private LocalDateTime assignedDate;
    private LocalDateTime dueDate;
    private Long creatorId;
    private Long assigneeId;

    private String category;
    private Integer priority;



}
