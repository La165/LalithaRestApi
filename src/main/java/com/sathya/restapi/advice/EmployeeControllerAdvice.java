package com.sathya.restapi.advice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.restapi.exception.EmployeeNotFoundException;
import com.sathya.restapi.exception.IllegalDeptArgumentException;

import com.sathya.restapi.models.APIErrorResponse;

import jakarta.el.MethodNotFoundException;

@RestControllerAdvice
public class EmployeeControllerAdvice {
@ExceptionHandler(EmployeeNotFoundException.class)
public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex)
{
	APIErrorResponse apiErrorResponse=new APIErrorResponse();
	apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
	apiErrorResponse.setMessage(ex.getMessage());
	apiErrorResponse.setDateTime(LocalDateTime.now());
	
	return ResponseEntity.status(HttpStatus.NOT_FOUND)
			.header("error info","employee not found")
			.body(apiErrorResponse);
}


@ExceptionHandler(IllegalDeptArgumentException.class)
public ResponseEntity<APIErrorResponse> IllegalDeptArgument(IllegalDeptArgumentException ex)
{
	APIErrorResponse apiErrorResponse=new APIErrorResponse();
	apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
	apiErrorResponse.setMessage(ex.getMessage());
	apiErrorResponse.setDateTime(LocalDateTime.now());
	
	return ResponseEntity.status(HttpStatus.BAD_REQUEST)
			.header("error-info","department is not valid")
			.body(apiErrorResponse);
}


@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<Map<String,String>> MethodArgumentNotValid(MethodArgumentNotValidException ex)
{
	Map<String,String> errors=new HashMap<>();
	
		ex.getBindingResult()
		 .getFieldErrors().forEach(error -> {
	        String fieldName = error.getField();  // field name
	        String message = error.getDefaultMessage();  // validation message
	        errors.put(fieldName, message);
	    });
	
	
	return ResponseEntity.status(HttpStatus.BAD_REQUEST)
			.header("error-info","argument is not valid")
			.body(errors);
}
}
