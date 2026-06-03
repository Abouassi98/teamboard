package com.training.teamboard.projects.reponse;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse {
    private String errorDescription;
    private String errorCode;
}
