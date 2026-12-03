package com.jsp.exception;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(value = IdNotFoundException.class)
	public ResponseEntity<?> handleIdNotFoundException(IdNotFoundException id) {
		ErrorResponse errorResponse = new ErrorResponse(LocalDate.now(), "Id Not Exists", id.getMessage());
		return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(value = DataNotFoundException.class)
	public ResponseEntity<?> handleDataNotFoundException(DataNotFoundException data) {
		ErrorResponse errorResponse = new ErrorResponse(LocalDate.now(), "Data Not Exists", data.getMessage());
		return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
	}
}
