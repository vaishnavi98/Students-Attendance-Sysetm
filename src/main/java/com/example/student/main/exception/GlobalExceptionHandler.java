package com.example.student.main.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<?> handleRuntime(RuntimeException exp){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exp.getMessage());
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleGeneral(Exception e){
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went Wrong");
	}
	
}
