package com.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    

    @ExceptionHandler(ArithmeticException.class)
    public String handleArithmeticException(ArithmeticException ex){

        return "Cannot divide by zero";
    }



    @ExceptionHandler(ArrayIndexOutOfBoundsException.class)
    public String handleArrayIndexOutOfBoundsException(ArrayIndexOutOfBoundsException ex){

        return  "Index size is larger";

    }


    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<String> handleStudentNotFound(StudentNotFoundException ex){

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());

    }

}
