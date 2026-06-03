package com.training.teamboard.repos;

import com.training.teamboard.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    @Query(value = "SELECT * FROM teamboard.tasks WHERE project_id = :projectId", nativeQuery = true)
    List<Task> findTasksByProjectId(Integer projectId);

    @Query(value = "SELECT * FROM teamboard.tasks WHERE project_id = :projectId AND status = 'TODO'", nativeQuery = true)
    List<Task> findTODOTasksByProjectId(Integer projectId);

}
