package com.training.teamboard.tasks;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.training.teamboard.tasks.requests.CreateTaskRequest;
import com.training.teamboard.tasks.requests.UpdateTaskStatus;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;



@RestController
@RequiredArgsConstructor
@RequestMapping("/tasks")
public class TasksController {
    
    private final TasksService tasksService;
    
    @PostMapping("/projects/{projectId}/createTask")
    public ResponseEntity<?> createTask(@PathVariable("projectId") int projectId, @RequestBody @Valid CreateTaskRequest taskReq) {
        return tasksService.createTask(projectId, taskReq);
    }

    @GetMapping("/projects/{projectId}/tasks")
    public ResponseEntity<?> getTasksByProjectId(@PathVariable("projectId") int projectId) {
        return tasksService.getTasksByProjectId(projectId);
    }

    @PatchMapping("/{taskId}/updateStatus") 
    public ResponseEntity<?> updateTask(@PathVariable("taskId") int taskId, @RequestBody @Valid UpdateTaskStatus taskReq) {
        return tasksService.updateTask(taskId, taskReq);
    }

    @DeleteMapping("/{taskId}/delete")
    public ResponseEntity<?> deleteTask(@PathVariable("taskId") int taskId) {
        return tasksService.deleteTask(taskId);
    }
    
}
