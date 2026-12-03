package com.jsp.exception;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class ErrorResponse {
	private LocalDate date;
	private String name;
	private String errorMsg;
	public ErrorResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ErrorResponse(LocalDate date, String name, String errorMsg) {
		super();
		this.date = date;
		this.name = name;
		this.errorMsg = errorMsg;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getErrorMsg() {
		return errorMsg;
	}
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}
	
	
}
