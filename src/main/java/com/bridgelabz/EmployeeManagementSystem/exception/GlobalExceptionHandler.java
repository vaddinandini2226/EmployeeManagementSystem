package com.bridgelabz.EmployeeManagementSystem.exception;

import lombok.val;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
//import org.springframework.dao.DataIntegrityViolationException;
//import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleEmployeeNotFound(EmployeeNotFoundException e)
    {
        Map<String,Object> response=new HashMap<>();
        response.put("Status", HttpStatus.NOT_FOUND.value());
        response.put("Message",e.getMessage());
        response.put("TimeStamp", LocalDateTime.now());
         return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleMethods(MethodArgumentNotValidException e)
    {
        Map<String,Object> res=new HashMap<>();
        res.put("Status",HttpStatus.BAD_REQUEST);
        res.put("Message",e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,Object>> handleDataIntegerity(DataIntegrityViolationException e)
    {
        Map<String,Object> response=new HashMap<>();

        response.put("Status", HttpStatus.CONFLICT.value());
        response.put("Message","Database Constraint violation");
        response.put("Timestamp",LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> handleInvalidArgument(IllegalArgumentException e)
    {
        Map<String,Object> response=new HashMap<>();
        response.put("Status",HttpStatus.BAD_REQUEST.value());
        response.put("Message",e.getMessage());
        response.put("Time",LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handleGenericException(Exception e)
    {
        Map<String,Object> response=new HashMap<>();
        response.put("Status",HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("Message",e.getMessage());
        response.put("Time",LocalDateTime.now());
        return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }




}
