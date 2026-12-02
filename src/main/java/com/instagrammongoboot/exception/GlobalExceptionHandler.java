package com.instagrammongoboot.exception;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<Map<String,Object>> notFound(UserNotFoundException ex) {
        return body(HttpStatus.NOT_FOUND, ex.getMessage());
    }
	
	
	private ResponseEntity<Map<String,Object>> body(HttpStatus status, String message) {
        Map<String,Object> result = new LinkedHashMap<>();
        result.put("status", status.value());
        result.put("message", message);
        return ResponseEntity.status(status).body(result);
    }
	
	private ResponseEntity<Map<String,Object>> bodyCatch(HttpStatus status, String message){
		Map<String,Object> result = new LinkedHashMap<>();
		result.put("status", status.value());
		result.put("message",message);
;		return ResponseEntity.status(status).body(result);
	}



}
