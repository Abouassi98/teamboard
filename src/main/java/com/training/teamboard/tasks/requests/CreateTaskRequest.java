package com.training.teamboard.tasks.requests;

import lombok.Getter;

import com.training.teamboard.entities.Priority;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import lombok.Setter;

@Getter
@Setter
public class CreateTaskRequest {
    @Pattern(regexp = "^[a-zA-Z]{5,20}$", message = "name must be 5-20 letters only")
    @NotBlank(message = "Title cannot be blank")
    private String title;

    @Pattern(regexp = "^[a-zA-Z]{10,100}$", message = "Description must be 10-100 characters long")
    @NotBlank(message = "Description cannot be blank")
    private String description;

    @NotNull(message = "Priority cannot be empty")
    private Priority priority;

}
