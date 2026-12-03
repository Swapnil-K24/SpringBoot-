package com.jsp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.dao.JobsDao;
import com.jsp.entity.Jobs;

@Service
public class JobsService {
	@Autowired
	JobsDao dao;
	
	public Jobs save(Jobs j) {
		Jobs js = dao.save(j);
		return js;
	}

	public List<Jobs> saveAll(List<Jobs> j) {
		List<Jobs> l = dao.saveAll(j);
		return l;
	}
	
	public Jobs update(Jobs j, Integer id) {
		Optional<Jobs> op = dao.findById(id);
		if(op.isPresent()) {
			Jobs j1 = op.get();
			j1.setCname(j.getCname());
			j1.setPosition(j.getPosition());
			j1.setSalary(j.getSalary());
			
			dao.save(j1);
			return j1;
		}
		return null;
	}
	
	public Jobs read(Jobs j, Integer id) {
		Optional<Jobs> op = dao.findById(id);
		if(op.isPresent()) {
			return op.get();
		}
		return null;
	}
	
	public List<Jobs> readAll() {
		List<Jobs> all = dao.findAll();
		return all;
	}
	
	public Jobs delete(Jobs j, Integer id) {
		Optional<Jobs> op = dao.findById(id);
		if(op.isPresent()) {
			dao.delete(j);
		}
		return op.get();
	}
	
	public void deleteAll() {
		dao.deleteAll();
	}
}
