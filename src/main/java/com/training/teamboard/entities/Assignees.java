package com.training.teamboard.entities;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;

@Getter
@Setter
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "task_assignment", schema = "teamboard")
public class Assignees {
    @Id
    @Column(name = "task_id")
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer taskId;
    @Column(name = "member_id")
    private Integer memberId;
    @Column(name = "assigned_at")
    private Timestamp assignedAt;
}
