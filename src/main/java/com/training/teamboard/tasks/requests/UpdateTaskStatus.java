package com.training.teamboard.tasks.requests;


import com.training.teamboard.entities.Status;


import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTaskStatus {
    @NotNull(message = "Status cannot be empty")
    private Status status;
}
