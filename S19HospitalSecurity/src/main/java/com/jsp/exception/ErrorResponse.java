package com.jsp.exception;

import java.time.LocalDate;

public class ErrorResponse {
	private LocalDate date;
	private String message;
	private String error;
	public ErrorResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ErrorResponse(LocalDate date, String message, String error) {
		super();
		this.date = date;
		this.message = message;
		this.error = error;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	
	
}
