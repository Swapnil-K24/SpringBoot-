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

import com.jsp.entity.Bike;
import com.jsp.service.BikeService;

@Controller
@ResponseBody
@RequestMapping(value = "/bike")
public class BikeController {
	@Autowired
	BikeService service;
	
	@PostMapping(value = "/insert")
	public ResponseEntity<Bike> insert(@RequestBody Bike b) {
		Bike save = service.insert(b);
		return new ResponseEntity<Bike>(save, HttpStatusCode.valueOf(201));
	}
	
	@PostMapping(value = "/insertall")
	public ResponseEntity<List<Bike>> insertAll(@RequestBody List<Bike> b) {
		List<Bike> all = service.insertall(b);
		return new ResponseEntity<>(all, HttpStatus.CREATED);
	}
	
	@GetMapping(value = "/read/{id}")
	public ResponseEntity<Bike> read(@PathVariable String id) {
		Bike r = service.read(id);
		return new ResponseEntity<>(r, HttpStatus.FOUND);
	}
	
	@GetMapping(value = "/readbyname/{name}")
	public ResponseEntity<Bike> findById(@PathVariable String name) {
		Bike byId = service.getByName(name);
		return new ResponseEntity<>(byId, HttpStatus.FOUND);
	}
	
	@GetMapping(value = "/readall")
	public ResponseEntity<List<Bike>> readall(){
		List<Bike> all = service.readall();
		return new ResponseEntity<List<Bike>>(all, HttpStatus.OK);
	}
	
	@PutMapping(value = "/update")
	public ResponseEntity<Bike> update(@RequestBody Bike b, @PathVariable String id) {
		Bike up = service.update(b, id);
		return new ResponseEntity<Bike>(up, HttpStatus.CREATED);
	}
	
	@DeleteMapping(value = "/delete/{id}")
	public ResponseEntity<Bike> delete(Bike b, String id) {
		Bike d = service.delete(b, id);
		return new ResponseEntity<>(d, HttpStatus.GONE);
	}
	
	@DeleteMapping(value = "/deleteall")
	public void deleteAll() {
		service.deleteAll();
	}
	
}
