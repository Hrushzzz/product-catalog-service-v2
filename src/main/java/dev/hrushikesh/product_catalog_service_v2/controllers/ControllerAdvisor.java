package dev.hrushikesh.product_catalog_service_v2.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerAdvisor {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(Exception exception) {
        /*
        logic additional
         */
        return new ResponseEntity<>(exception.getMessage(),  HttpStatus.BAD_REQUEST);
    }
}
