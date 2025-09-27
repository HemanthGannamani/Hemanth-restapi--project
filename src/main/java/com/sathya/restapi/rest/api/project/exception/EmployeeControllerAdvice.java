package com.sathya.restapi.rest.api.project.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import com.sathya.restapi.rest.api.project.models.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex){
		APIErrorResponse apiErrorResponse=new APIErrorResponse();
		apiErrorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.header("error info","the employee not found")
				.body(apiErrorResponse);
	}
	
	
	@ExceptionHandler(IllegaldepartmentArgumentException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(IllegaldepartmentArgumentException ex){
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		apiErrorResponse.setStatuscode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.header("error info", "the employee with department not found")
				.body(apiErrorResponse);
	
	}
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>>handlingmethodargs(MethodArgumentNotValidException ex)
		{
			Map<String,String>errorMessage= new HashMap<>();
			ex.getBindingResult()
			  .getAllErrors()
			  .forEach(error ->{
				  String message = error.getDefaultMessage();
				  String fieldName = ((FieldError)error).getField();
				  errorMessage.put(fieldName, message);
				  
			  });
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
		              .header("error info","Validations are failed")
		              .body(errorMessage);
		}

	}
	


