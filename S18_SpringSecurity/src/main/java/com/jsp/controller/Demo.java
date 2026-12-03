package com.jsp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Demo {
	@GetMapping(value = "/get")
	public String get() {
		return "Spring Security";
	}
	
	@GetMapping(value = "/home")
	public String home() {
		return "Welcome to home page";
	}
	
	@GetMapping(value = "/about")
	public String about() {
		return "Welcome is about page";
	}
	
	@GetMapping(value = "/contact")
	public String contact() {
		return "Welcome to contact page";
	}
	
	@GetMapping(value = "/log")
	public String login() {
		return "Welcome to login page";
	}
}
// response entity , exception handling , spring security.
