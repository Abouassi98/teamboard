package com.training.teamboard.repos;

import com.training.teamboard.entities.Project;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.transaction.annotation.Transactional;


public interface ProjectRepository extends JpaRepository<Project, Integer> {

    @Query(value = "SELECT * FROM TEAMBOARD.PROJECTS WHERE NAME = :name", nativeQuery = true)
    Project findByName(@Param("name") String name);

    @Modifying
    @Query(value = "UPDATE TEAMBOARD.PROJECTS SET NAME = :name, DESCRIPTION = :description WHERE PROJECT_ID = :projectId", nativeQuery = true)
    void updateNameOrDescription(@Param("projectId")  Integer projectId, @Param("name") String name, @Param("description") String description);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM TEAMBOARD.PROJECTS WHERE PROJECT_ID = :projectId", nativeQuery = true)
    void deleteProject(@Param("projectId")  Integer projectId);

    
    @Query(value = "SELECT * FROM TEAMBOARD.PROJECTS WHERE PROJECT_ID = :projectId", nativeQuery = true)
    Optional<Project> findProjectById(@Param("projectId")  Integer projectId);


    

}
