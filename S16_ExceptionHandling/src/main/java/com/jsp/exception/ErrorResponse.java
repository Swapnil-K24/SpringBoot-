package com.jsp.exception;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class ErrorResponse {
	private LocalDate time;
	private String name;
	private String errormsg;
	public ErrorResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ErrorResponse(LocalDate time, String name, String errormsg) {
		super();
		this.time = time;
		this.name = name;
		this.errormsg = errormsg;
	}
	public LocalDate getTime() {
		return time;
	}
	public void setTime(LocalDate time) {
		this.time = time;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getErrormsg() {
		return errormsg;
	}
	public void setErrormsg(String errormsg) {
		this.errormsg = errormsg;
	}
}
