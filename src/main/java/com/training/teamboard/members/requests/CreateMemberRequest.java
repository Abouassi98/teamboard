package com.training.teamboard.members.requests;

import com.training.teamboard.entities.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateMemberRequest {

    @Pattern(regexp = "^[a-zA-Z]{5,20}$", message = "name must be 5-20 letters only")
    @NotBlank(message = "name field cannot be blank")
    private String name;

    @NotNull(message = "role cannot be empty")
    private Role role;

    @Email(message = "Invalid email format")
    @NotBlank(message = "email field cannot be blank")
    private String email;

}

