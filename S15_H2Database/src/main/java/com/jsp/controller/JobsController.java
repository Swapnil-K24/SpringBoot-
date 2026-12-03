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

import com.jsp.entity.Jobs;
import com.jsp.service.JobsService;

@RestController
@RequestMapping(value = "/job")
public class JobsController {
	@Autowired
	JobsService service;
	
	@PostMapping(value = "/insert")
	public Jobs insert(@RequestBody Jobs j) {
		Jobs save = service.save(j);
		return save;
	}
	
	@PostMapping(value = "/insertall")
	public List<Jobs> insertAll(@RequestBody List<Jobs> j) {
		List<Jobs> l = service.saveAll(j);
		return l;
	}
	
	@PutMapping(value = "/update/{id}")
	public Jobs update(@RequestBody Jobs j, @PathVariable Integer id) {
		Jobs up = service.update(j, id);
		return up;
	}
	
	@GetMapping(value = "/read/{id}")
	public Jobs read(@RequestBody Jobs j, @PathVariable Integer id) {
		Jobs jobs = service.read(j, id);
		return jobs;
	}
	
	@GetMapping(value = "/readall")
	public List<Jobs> readAll() {
		List<Jobs> all = service.readAll();
		return all;
	}
	
	@DeleteMapping(value = "/delete/{id}")
	public Jobs delete(@RequestBody Jobs j, @PathVariable Integer id) {
		Jobs delete = service.delete(j, id);
		return delete;
	}
	
	@DeleteMapping(value = "/deleteall")
	public void deleteAll() {
		service.deleteAll();
	}
}
