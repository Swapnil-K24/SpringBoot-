package com.jsp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.entity.Laptop;
import com.jsp.service.LaptopService;

@Controller
@ResponseBody
//@RestController
@RequestMapping(value = "/laptop")
public class LaptopController {
	
	@Autowired
	LaptopService service;
	
	@PostMapping(value = "/save")
	public Laptop create(@RequestBody Laptop l) {
		Laptop save = service.save(l);
		return save;
	}
	
	@PostMapping(value = "/saveall")
	public List<Laptop> createAll(@RequestBody List<Laptop> l) {
		return service.saveAll(l);
	}
	
	@GetMapping(value = "/read")
	public List<Laptop> fetch() {
		List<Laptop> l1 = service.read();
		return l1;
	}
	
	@PutMapping(value = "/update/{id}")
	public Laptop update(@PathVariable String id,@RequestBody Laptop l) {
		Laptop s = service.update(id,l);
		return s;
	}
	
	@DeleteMapping(value = "/del/{id}")
	public Laptop delete(@PathVariable String id) {
		return service.deleteById(id);
	}
	
	@DeleteMapping(value = "/delall")
	public void deleteAll() {
		service.deleteAll();
	}
}
