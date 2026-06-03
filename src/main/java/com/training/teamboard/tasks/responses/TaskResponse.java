package com.training.teamboard.tasks.responses;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.sql.Timestamp;

@Getter
@Setter
@Builder
public class TaskResponse {
    private Integer taskId;
    private String title;
    private String description;
    private String priority;
    private String status;
    private Timestamp createdAt;
}
