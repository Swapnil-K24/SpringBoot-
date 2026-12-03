package com.jsp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.entity.Hospital;
import com.jsp.service.HospitalService;

@RestController
@RequestMapping(value = "/hospital")
public class HospitalController {

	@Autowired
	HospitalService service;
	
	@PostMapping(value = "/insert")
	public ResponseEntity<Hospital> insert(@RequestBody Hospital h) {
		Hospital save = service.insert(h);
		return new ResponseEntity<>(save, HttpStatus.ACCEPTED);
	}
	
	@PostMapping(value = "/insertall")
	public ResponseEntity<List<Hospital>> insertAll(@RequestBody List<Hospital> h) {
		List<Hospital> insertAll = service.insertAll(h);
		return new ResponseEntity<>(insertAll, HttpStatus.ACCEPTED);
	}
	
	@GetMapping(value = "/read/{id}")
	public ResponseEntity<Hospital> read(@PathVariable String id) {
		Hospital hospital = service.read(id);
		return new ResponseEntity<Hospital>(hospital, HttpStatus.OK);
	}
	
	@GetMapping(value = "/readall")
	public ResponseEntity<List<Hospital>> readAll() {
		List<Hospital> all = service.readAll();
		return new ResponseEntity<List<Hospital>>(all, HttpStatus.OK);
	}
	
	@PutMapping(value = "/update/{id}")
	public ResponseEntity<Hospital> update(@RequestBody Hospital h, @PathVariable String id) {
		Hospital update = service.update(h, id);
		return new ResponseEntity<Hospital>(update, HttpStatus.OK);
	}
	
	@DeleteMapping(value = "/delete/{id}")
	public ResponseEntity<Hospital> delete(@PathVariable String id) {
		Hospital delete = service.delete(id);
		return new ResponseEntity<Hospital>(delete, HttpStatus.GONE);
	}
	
	@DeleteMapping(value = "/deleteall")
	public ResponseEntity<Hospital> deleteAll() {
		service.deleteAll();
		return new ResponseEntity<Hospital>(HttpStatus.NO_CONTENT);
	}
}
