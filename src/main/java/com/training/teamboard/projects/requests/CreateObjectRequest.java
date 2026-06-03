package com.training.teamboard.projects.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateObjectRequest {
    @Pattern(regexp = "^[a-zA-Z]{5,20}$", message = "name must be 5-20 letters only")
    @NotBlank(message = "name field cannot be blank")
    private String name;

    @Pattern(regexp = "^[a-zA-Z0-9]{5,100}$", message = "description must be 5-100 letters and numbers only")
    @NotBlank(message = "description field cannot be blank")
    private String description;
}
