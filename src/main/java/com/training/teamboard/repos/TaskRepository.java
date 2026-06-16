package com.training.teamboard.repos;
import com.training.teamboard.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    @Query("SELECT t FROM Task t LEFT JOIN FETCH t.assignees WHERE t.project.projectId = :projectId")
    List<Task> findTasksByProjectId(@Param("projectId")  Integer projectId);

    @Query(value = "SELECT * FROM teamboard.tasks WHERE project_id = :projectId AND status = 'TODO'", nativeQuery = true)
    List<Task> findTODOTasksByProjectId(@Param("projectId")  Integer projectId);

}
