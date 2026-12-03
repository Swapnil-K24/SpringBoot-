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
import org.springframework.web.service.annotation.DeleteExchange;

import com.jsp.entity.Person;
import com.jsp.service.PersonService;

//@RestController
@Controller
@ResponseBody
@RequestMapping(value = "/person")
public class PersonController {
	@Autowired
	PersonService service;
	
	@PostMapping(value = "/insert")
	public Person save(@RequestBody Person p) {
		Person s = service.save(p);
		return s;
	}
	
	@PostMapping(value = "/insertAll")
	public List<Person> saveAll(@RequestBody List<Person> p) {
		List<Person> all = service.saveAll(p);
		return all;
	}
	
	
	@GetMapping(value = "/read")
	public List<Person> read() {
		List<Person> l = service.read();
		return l;
	}
	
	
	@PutMapping(value = "/update/{id}")
	public Person update(@PathVariable String id, @RequestBody Person p) {
		Person u = service.update(id, p);
		return u;
	}
	
	
	@DeleteMapping(value = "/delete/{id}")
	public Person delById(@PathVariable String id) {
		Person d = service.deleById(id);
		return d;
	}
	
	@DeleteMapping(value = "/deleteall")
	public void del() {
		service.deleteAll();
	}
}
