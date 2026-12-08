package com.academic.academicenrollment.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handleNoSuchElementException(NoSuchElementException noSuchElementException)
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Requested resource not found");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleMethodArgumentNotValidException(MethodArgumentNotValidException methodArgumentNotValidException)
    {
        List<FieldError> fieldErrorList;
        fieldErrorList = methodArgumentNotValidException.getBindingResult().getFieldErrors();

        StringBuilder error = new StringBuilder();
        for(FieldError fieldError : fieldErrorList)
        {
            error.append(fieldError.getField()).append(" : ").
                    append(fieldError.getDefaultMessage()).append("\n");
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.toString());
    }
}
