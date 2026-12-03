package com.jsp.exception;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//@ControllerAdvice
//@ResponseBody
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(value = CarNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleCarNotFound(CarNotFoundException c) {
		ErrorResponse errorResponse = new ErrorResponse(LocalDate.now(), "Car not exist", c.getMessage());
		return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(value = IdNotFoundException.class)
	public ResponseEntity<?> handleIdNotFound(IdNotFoundException i) {
		ErrorResponse errorResponse = new ErrorResponse(LocalDate.now(), "Id not exist", i.getMessage());
		return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.BAD_REQUEST);
	}
}

