package com.project.reactive_bookstore.exceptions;

import java.time.LocalDateTime;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice("com.project.reactive_bookstore")
public class GlobleExceptionHandler 
{
	
	@ExceptionHandler(exception = ResourceNotFound.class)
	public ResponseEntity<ExceptionResponce> resourceNotFoundHandler(Throwable t)
	{
		return new ResponseEntity<>(new ExceptionResponce(HttpStatus.NOT_FOUND.value(), t.getMessage(), LocalDateTime.now()), HttpStatus.NOT_FOUND) ;
	}
	
	 	
	 
	 @ExceptionHandler(Exception.class)
	    public ResponseEntity<ExceptionResponce> handleGeneric(Exception ex) {
	        ExceptionResponce response = new ExceptionResponce(
	                HttpStatus.INTERNAL_SERVER_ERROR.value(),
	                ex.getMessage(),
	                LocalDateTime.now()
	        );
	        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
}
