package com.managementApp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.managementApp.dto.ResponseStructure;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleRNFE(ResourceNotFoundException e){
		ResponseStructure<String> structure= new ResponseStructure<String>();
		
		structure.setStatusCode(HttpStatus.NOT_FOUND.value());
		structure.setMessage("Exception");
		structure.setData(e.getMessage());
		
		return new ResponseEntity<ResponseStructure<String>>(structure,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(IllegalOperationException.class)
	public ResponseEntity<ResponseStructure<String>> handleIllegal(IllegalOperationException ex) {

		ResponseStructure<String> structure = new ResponseStructure<>();

		structure.setStatusCode(HttpStatus.BAD_REQUEST.value());
		structure.setMessage("Invalid Operation");
		structure.setData(ex.getMessage());

		return new ResponseEntity<>(structure, HttpStatus.BAD_REQUEST);
	}
}
