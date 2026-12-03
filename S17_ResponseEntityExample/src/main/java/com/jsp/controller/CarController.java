package com.jsp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.jsp.entity.Car;
import com.jsp.service.CarService;

@Controller
@ResponseBody
@RequestMapping(value = "/car")
public class CarController {
	@Autowired
	CarService service;
	
	@PostMapping(value = "/insert")
	public ResponseEntity<Car> insert(@RequestBody Car c) {
		Car s = service.save(c);
		return new ResponseEntity<>(s, HttpStatusCode.valueOf(201));
	}
	
	@PostMapping(value = "/insertall")
	public ResponseEntity<List<Car>> insertAll(@RequestBody List<Car> c) {
		List<Car> all = service.saveAll(c);
		return new ResponseEntity<>(all, HttpStatus.CREATED);
	}
	
	@GetMapping(value = "/read/{id}")
	public ResponseEntity<Car> read(@PathVariable String id) {
		Car c = service.read(id);
		return new ResponseEntity<>(c, HttpStatus.FOUND);
	}
	
	@GetMapping(value = "/readall")
	public ResponseEntity<List<Car>> readAll() {
		List<Car> all = service.readAll();
		return new ResponseEntity<>(all, HttpStatus.FOUND);
	}
	
	@PutMapping(value = "/update/{id}")
	public ResponseEntity<Car> update(@RequestBody Car c, @PathVariable String id) {
		Car up = service.update(c, id);
		return new ResponseEntity<>(up, HttpStatus.OK);
	}
	
	@DeleteMapping(value = "/delete/{id}")
	public ResponseEntity<Car> delete(@PathVariable String id) {
		Car del = service.delete(id);
		return new ResponseEntity<>(del, HttpStatus.GONE);
	}
	
	
	
	
	
	
	
	
	
	
}
