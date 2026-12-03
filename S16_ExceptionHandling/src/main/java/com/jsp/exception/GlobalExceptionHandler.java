package com.jsp.exception;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@ControllerAdvice
@ResponseBody
//@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(value = BikeNotFoundException.class)
	public ResponseEntity<?> handleBikeNotFound(BikeNotFoundException b) {
		ErrorResponse errorResponse = new ErrorResponse(LocalDate.now(), "Bike not exist", b.getMessage());
		return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(value = IdNotFoundException.class)
	public ResponseEntity<?> handleIdNotFound(IdNotFoundException id) {
		ErrorResponse errorResponse = new ErrorResponse(LocalDate.now(), "Id not found", id.getMessage());
		return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
	}
}

