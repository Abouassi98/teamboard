package com.training.teamboard.projects.requests;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateNameOrDescriptionRequest {
//    @Pattern(regexp = "^[a-zA-Z]{5,20}$", message = "name must be 5-20 letters only")
    private String name;
//    @Pattern(regexp = "^[a-zA-Z0-9]{5,100}$", message = "description must be 5-100 letters and numbers only")
    private String description;
}
