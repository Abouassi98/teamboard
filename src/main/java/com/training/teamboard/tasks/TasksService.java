package com.training.teamboard.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.training.teamboard.entities.Project;
import com.training.teamboard.entities.Task;
import com.training.teamboard.repos.ProjectRepository;
import com.training.teamboard.repos.TaskRepository;
import com.training.teamboard.tasks.requests.CreateTaskRequest;
import com.training.teamboard.tasks.requests.UpdateTaskStatus;
import com.training.teamboard.tasks.responses.TaskResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TasksService {
    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    public ResponseEntity<?> createTask(int projectId, CreateTaskRequest taskReq) {

        Optional<Project> project = projectRepository.findProjectById(projectId);
        if (!project.isPresent()) {
            return ResponseEntity.badRequest().body("Project not found");
        }
        Task newTask = Task.builder()
                .project(project.get())
                .title(taskReq.getTitle())
                .description(taskReq.getDescription())
                .priority(taskReq.getPriority())
                .build();
        taskRepository.save(newTask);
        return ResponseEntity.ok("Task created");
    }

    public ResponseEntity<?> getTasksByProjectId(int projectId) {

        List<Task> tasks = taskRepository.findTasksByProjectId(projectId);

        List<TaskResponse> taskResponses = new ArrayList<>();
        for (Task task : tasks) {
            taskResponses.add(TaskResponse.builder()
                    .taskId(task.getTaskId())
                    .title(task.getTitle())
                    .description(task.getDescription())
                    .priority(task.getPriority() != null ? task.getPriority().name() : null)
                    .status(task.getStatus())
                    .createdAt(task.getCreatedAt())
                    .build());
        }
        return ResponseEntity.ok(taskResponses);
    }

    public ResponseEntity<?> updateTask(int taskId, UpdateTaskStatus taskReq) {
        Optional<Task> task = taskRepository.findById(taskId);
        if (!task.isPresent()) {
            return ResponseEntity.badRequest().body("Task not found");
        }
       
        taskRepository.save(task.get());
        return ResponseEntity.ok("Task updated");
    }

    public ResponseEntity<?> deleteTask(int taskId) {
        Optional<Task> task = taskRepository.findById(taskId);
        if (!task.isPresent()) {
            return ResponseEntity.badRequest().body("Task not found");
        }
        taskRepository.delete(task.get());
        return ResponseEntity.ok("Task deleted");
    }
}
