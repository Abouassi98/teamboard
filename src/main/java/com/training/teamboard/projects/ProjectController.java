package com.training.teamboard.projects;
import com.training.teamboard.projects.reponse.ProjectSummaryResponse;
import com.training.teamboard.projects.requests.CreateObjectRequest;
import com.training.teamboard.projects.requests.UpdateNameOrDescriptionRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;


    @GetMapping("/projects")
    public List<ProjectSummaryResponse> getProjects() {
        return projectService.getProjects();
    }

    @PostMapping("/createProject")
    public ResponseEntity<?> createProject(@RequestBody @Valid CreateObjectRequest createObjectRequest) {
        return projectService.createProject(createObjectRequest);
    }

    @GetMapping("/projects/{id}")
    public ResponseEntity<?> getProjectById(@PathVariable("id") Integer id) {
        return projectService.getProjectById(id);
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<?> updateProjectNameOrDescription(@PathVariable Integer id, @RequestBody @Valid UpdateNameOrDescriptionRequest updateNameOrDescriptionRequest) {
        return projectService.updateProjectNameOrDescription(id, updateNameOrDescriptionRequest);
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable Integer id) {
        return projectService.deleteProject(id);
    }
}
