package com.jsp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.entity.Organization;
import com.jsp.service.OrgService;

@RestController
@RequestMapping(value = "/org")
public class OrgController {
	@Autowired
	OrgService service;
	
	@PostMapping(value = "/insert")
	public Organization insert(@RequestBody Organization o) {
		Organization s = service.save(o);
		return s;
	}
	
	@PostMapping(value = "/insertall")
	public List<Organization> insertAll(@RequestBody List<Organization> o) {
		List<Organization> l = service.saveAll(o);
		return l;
	}
	
	@GetMapping(value = "/read/{id}")
	public Organization read(@PathVariable String id) {
		Organization o = service.read(id);
		return o;
	}
	
	@GetMapping(value = "/readall")
	public List<Organization> readall() {
		List<Organization> r = service.readall();
		return r;
	}
	
	@PutMapping(value = "/update/{id}")
	public Organization update(@RequestBody Organization o,@PathVariable String id) {
		Organization up = service.update(o, id);
		return up; 
	}
	
	@DeleteMapping(value = "/delete/{id}")
	public Organization delete(@RequestBody Organization o, @PathVariable String id) {
		Organization del = service.delete(o, id);
		return del;
	}
	
	@DeleteMapping(value = "/deleteall")
	public void deleteAll() {
		service.deleteAll();
	}
}
