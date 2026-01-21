package com.bn.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String,Object>>handleResourceNotFound(ResourceNotFoundException ex){
		Map<String,Object>error=new HashMap<>();
		error.put("timestamp", LocalDateTime.now());
		error.put("status code", HttpStatus.NOT_FOUND.value());
		error.put("error", "not found");
		error.put("message", ex.getMessage());
		return new ResponseEntity<Map<String,Object>>(error,HttpStatus.NOT_FOUND);
	}
//	@ExceptionHandler(UserNotFoundException.class)
//	public ResponseEntity<String>handleUserNotFoundException(UserNotFoundException ex){
//		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
//	}
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<Map<String,Object>>handleUserNotFoundException(UserNotFoundException ex){
		Map<String,Object>error=new HashMap<>();
		error.put("timestamp", LocalDateTime.now());
		error.put("status code", HttpStatus.NOT_FOUND.value());
		error.put("error", "not found");
		error.put("message", ex.getMessage());
		return new ResponseEntity<Map<String,Object>>(error,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String,Object>>handleGeneralException(Exception ex){
		Map<String,Object>error=new HashMap<>();
		error.put("timestamp", LocalDateTime.now());
		error.put("status code", HttpStatus.INTERNAL_SERVER_ERROR.value());
		error.put("error", "Internal server error");
		error.put("message", ex.getMessage());
		return new ResponseEntity<Map<String,Object>>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
}
