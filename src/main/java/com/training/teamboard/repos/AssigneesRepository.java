package com.training.teamboard.repos;

import com.training.teamboard.entities.Assignees;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AssigneesRepository extends JpaRepository<Assignees, Integer> {
    @Query(value = "SELECT * FROM teamboard.TASK_ASSIGNMENT WHERE TASK_ID = :id", nativeQuery = true)
    List<Assignees> findAssigneesById(Integer id);

    @Query(value = "SELECT * FROM teamboard.TASK_ASSIGNMENT WHERE TASK_ID IN (:taskIds)", nativeQuery = true)
    List<Assignees> findByTaskIdList(List<Integer> taskIds);
}
