package com.example.demo.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	@ExceptionHandler(WrongInputUserCreationException.class)
	public ResponseEntity<String> handleWrongInputUserCreationException(WrongInputUserCreationException wronginput){
		
		return new ResponseEntity<>(wronginput.getMessage(), HttpStatus.NOT_FOUND);
    }

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> handleAllExceptions(Exception ex, WebRequest request) {
	    String path = ((ServletWebRequest) request).getRequest().getRequestURI();
	    if (path.contains("/v3/api-docs") || path.contains("/swagger-ui")) {
	        return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); // or let it pass silently
	    }
	    // Your normal error handling logic
	    else
	    	return null;
	}

	

}
