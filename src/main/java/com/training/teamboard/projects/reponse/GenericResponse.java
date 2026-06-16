package com.training.teamboard.projects.reponse;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse {
    private String status;
    private String error;
    private String message;
    private String timestamp;
}
