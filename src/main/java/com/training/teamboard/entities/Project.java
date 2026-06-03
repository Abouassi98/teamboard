package com.training.teamboard.entities;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;
import java.util.List;

@Getter
@Setter
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "projects", schema = "teamboard")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private Integer projectId;
    @Column(name = "name")
    private String projectName;
    @Column(name = "description")
    private String description;
    @Column(name = "created_at")
    private Timestamp createdAt;
    @OneToMany
    @JoinColumn(name = "project_id") // the FK column in the tasks table and to tell jpa where to find the connection  It's saying: "Go to the tasks table, look at the column called project_id, and find all rows where project_id matches this project's ID." 
    private List<Task> tasks;

}
