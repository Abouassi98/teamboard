package com.training.teamboard.projects.exceptions;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.training.teamboard.projects.reponse.GenericResponse;

@RestControllerAdvice
// this class is used to handle exceptions globally
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMyErrors(MethodArgumentNotValidException exception) {

        // Dig into the exception to extract JUST your custom message
        FieldError fieldError = exception.getBindingResult().getFieldError();
        String message = (fieldError != null) ? fieldError.getDefaultMessage() : "Unknown error";
        GenericResponse response = GenericResponse.builder()
                .errorCode("400")
                .errorDescription(message)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<?> handleBusinessException(BusinessException exception) {
        String message = exception.getMessage();
        GenericResponse response = GenericResponse.builder()
                .errorCode("409")
                .errorDescription(message)
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

}
