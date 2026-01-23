package com.avizva.app2.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<String> productNotFound(){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product does not exist in database");
    }

    @ExceptionHandler(ProductNameCanNotBeNull.class)
    public ResponseEntity<String> productNameNotFound(){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Name cannot be null");
    }
}
