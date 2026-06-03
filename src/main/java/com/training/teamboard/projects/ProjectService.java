package com.training.teamboard.projects;

import com.google.gson.Gson;
import com.training.teamboard.entities.Project;
import com.training.teamboard.projects.exceptions.BusinessException;
import com.training.teamboard.projects.reponse.GenericResponse;
import com.training.teamboard.projects.reponse.ProjectSummaryResponse;
import com.training.teamboard.projects.requests.CreateObjectRequest;
import com.training.teamboard.projects.requests.UpdateNameOrDescriptionRequest;

import com.training.teamboard.repos.ProjectRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public List<ProjectSummaryResponse> getProjects() {
        // 1. Get ALL projects from DB
        List<Project> projects = projectRepository.findAll();

        List<ProjectSummaryResponse> projectSummaryResponses = new ArrayList<>();

        for (Project project : projects) {
            ProjectSummaryResponse projectSummaryResponse = ProjectSummaryResponse.builder()
                    .projectId(project.getProjectId())
                    .name(project.getProjectName())
                    .description(project.getDescription())
                    .taskCount(project.getTasks().size())
                    .build();

            projectSummaryResponses.add(projectSummaryResponse);
        }

        return projectSummaryResponses;
    }

    public ResponseEntity<?> createProject(CreateObjectRequest createObjectRequest) {
        System.out.println("Received CreateObjectRequest: " + new Gson().toJson(createObjectRequest));

        Project existingProject = projectRepository.findByName(createObjectRequest.getName());

        if (existingProject != null) {
            String error = "Project with this name already exists: " + existingProject.getProjectName();
            System.out.println(error);

            GenericResponse genericResponse = GenericResponse.builder()
                    .errorDescription(error)
                    .errorCode("1")
                    .build();

            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(genericResponse);
        }

        Project newProject = Project.builder()
                .projectName(createObjectRequest.getName())
                .description(createObjectRequest.getDescription())
                .createdAt(Timestamp.valueOf(LocalDateTime.now()))
                .build();

        projectRepository.save(newProject);
        return ResponseEntity.ok().body(newProject);
    }

    public ResponseEntity<?> getProjectById(Integer id) {
        Project project = projectRepository.findById(id).orElse(null);

        if (project == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok().body(project);
    }

    public ResponseEntity<?> updateProjectNameOrDescription(Integer id, @Valid UpdateNameOrDescriptionRequest request) {
        Project existingProject = projectRepository.findById(id).orElse(null);

        if (existingProject == null) {
            System.out.println("No project found with ID: " + id);

            return ResponseEntity.ok().build();
        }

        existingProject
                .setProjectName(request.getName() == null ? existingProject.getProjectName() : request.getName());
        existingProject.setDescription(
                request.getDescription() == null ? existingProject.getDescription() : request.getDescription());
        projectRepository.save(existingProject);

        return ResponseEntity.ok().body(existingProject);
    }

    public ResponseEntity<?> deleteProject(Integer id) {
        Project project = projectRepository.findProjectById(id).orElse(null);
        if (project == null) {
            throw new BusinessException("Project with id " + id + " not found");
        }
        if (project.getTasks() != null && !project.getTasks().isEmpty()) {
            throw new BusinessException("Cannot delete project because it still has tasks assigned to it");

        }
        projectRepository.deleteProject(id);
        return ResponseEntity.ok().build();

    }
}
