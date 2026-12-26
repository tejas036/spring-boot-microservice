package com.tshub.department_service.exception;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<String> handleDeparmtnetNotFound(DepartmentNotFoundException ex){
        return ResponseEntity
                .status(HttpStatus.SC_NOT_FOUND)
                .body(ex.getMessage());
    }
}

