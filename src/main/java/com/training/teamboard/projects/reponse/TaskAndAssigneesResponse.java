package com.training.teamboard.projects.reponse;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.sql.Timestamp;
import java.util.List;

@Getter
@Setter
@Builder
public class TaskAndAssigneesResponse {
    private List<InnerTasks> tasks;

    @Getter
    @Setter
    @Builder
    public static class InnerTasks {
        private Integer taskId;
        private Integer projectId;
        private String title;
        private String description;
        private String priority;
        private String status;
        private Timestamp createdAt;
        private Timestamp completeAt;
        private List<AssigneeDetails> assignees;
    }

    @Getter
    @Setter
    @Builder
    public static class AssigneeDetails {
        private Integer memberId;
        private String name;
        private String role;
        private String email;
    }
}
