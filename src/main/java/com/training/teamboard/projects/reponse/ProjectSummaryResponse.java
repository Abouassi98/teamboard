package com.training.teamboard.projects.reponse;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ProjectSummaryResponse {

    private Integer projectId;
    private String name;
    private String description;
    private Integer taskCount;

}
