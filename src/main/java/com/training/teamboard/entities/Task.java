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
@Table(name = "tasks", schema = "teamboard")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "task_id")
    private Integer taskId;
    @Column(name = "title")
    private String title;
    @Column(name = "description")
    private String description;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "priority")
    private Priority priority = Priority.MEDIUM;
    @Builder.Default
    @Column(name = "status")
    private String status = "TODO";
    @Builder.Default
    @Column(name = "created_at")
    private Timestamp createdAt = new Timestamp(System.currentTimeMillis());
    @Column(name = "completed_at")
    private Timestamp completed_at;
    @ManyToMany
    @JoinTable(name = "task_assignment", schema = "teamboard", joinColumns = @JoinColumn(name = "task_id"), inverseJoinColumns = @JoinColumn(name = "member_id"))
    private List<Member> assignees;
    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

}
