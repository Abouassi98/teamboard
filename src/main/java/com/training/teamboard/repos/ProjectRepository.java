package com.training.teamboard.repos;

import com.training.teamboard.entities.Project;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer> {

    @Query(value = "SELECT * FROM TEAMBOARD.PROJECTS WHERE NAME = :name", nativeQuery = true)
    Project findByName(String name);

    @Modifying
    @Query(value = "UPDATE TEAMBOARD.PROJECTS SET NAME = :name, DESCRIPTION = :description WHERE PROJECT_ID = :projectId", nativeQuery = true)
    void updateNameOrDescription(Integer projectId, String name, String description);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM TEAMBOARD.PROJECTS WHERE PROJECT_ID = :projectId", nativeQuery = true)
    void deleteProject(Integer projectId);

    
    @Query(value = "SELECT * FROM TEAMBOARD.PROJECTS WHERE PROJECT_ID = :projectId", nativeQuery = true)
    Optional<Project> findProjectById(Integer projectId);
}
