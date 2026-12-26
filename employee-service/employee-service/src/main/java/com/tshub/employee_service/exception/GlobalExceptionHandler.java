package com.tshub.employee_service.exception;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class GlobalExceptionHandler {

    public ResponseEntity<String> handleNotFoundException(Exception ex)
    {
        return ResponseEntity
                .status(HttpStatus.SC_NOT_FOUND)
                .body(ex.getMessage());
    }
}
