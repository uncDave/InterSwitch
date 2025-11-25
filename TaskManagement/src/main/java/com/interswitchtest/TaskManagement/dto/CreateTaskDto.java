package com.interswitchtest.TaskManagement.dto;

import jakarta.persistence.Column;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CreateTaskDto {
    private String title;
    private String description;
    private String status;
    private Long creatorId;
    private Long assigneeId;
    private String category;
    private Integer priority;
}
