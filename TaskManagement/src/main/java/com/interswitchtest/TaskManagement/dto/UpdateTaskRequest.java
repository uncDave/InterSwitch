package com.interswitchtest.TaskManagement.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UpdateTaskRequest {
    private Long taskId;
    private String title;
    private String description;
    private String status;

}
