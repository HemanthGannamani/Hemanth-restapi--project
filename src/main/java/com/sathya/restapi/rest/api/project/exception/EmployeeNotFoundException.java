package com.sathya.restapi.rest.api.project.exception;

import lombok.experimental.SuperBuilder;

public class EmployeeNotFoundException extends RuntimeException {
	public EmployeeNotFoundException(String message) {
		super(message);
	}
//public class IllegaldepartmentArgumentException extends RuntimeException{
//	public IllegaldepartmentArgumentException(String message) {
//		super(message);
//	}
	
}
	


	


