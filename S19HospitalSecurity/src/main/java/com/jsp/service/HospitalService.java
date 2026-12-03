package com.jsp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.dao.HospitalDao;
import com.jsp.entity.Hospital;
import com.jsp.exception.IdNotFoundException;

@Service
public class HospitalService {
	@Autowired
	HospitalDao dao;
	
	public Hospital insert(Hospital h) {
		Hospital save = dao.save(h);
		return save;
	}
	
	public List<Hospital> insertAll(List<Hospital> h) {
		List<Hospital> saveAll = dao.saveAll(h);
		return saveAll;
	}
	
	public Hospital read(String id) {
		Optional<Hospital> op = Optional.of(dao.findById(id).orElseThrow(()->new IdNotFoundException("Id Not Found" + id)));
		if(op.isPresent()) {
			return op.get();
		}
		return null;
	}
	
	public List<Hospital> readAll() {
		List<Hospital> all = dao.findAll();
		return all;
	}
	
	public Hospital update(Hospital h, String id) {
		Optional<Hospital> op = Optional.of(dao.findById(id).orElseThrow(()->new IdNotFoundException("Id Not Nound" + id)));
		if(op.isPresent()) {
			Hospital h1 = op.get();
			h1.setName(h.getName());
			h1.setCity(h.getCity());
			h1.setPincode(h.getPincode());
			
			dao.save(h1);
			return h1;
		}
		return null;
	}
	
	public Hospital delete(String id) {
		Optional<Hospital> op = Optional.of(dao.findById(id).orElseThrow(()->new IdNotFoundException("Id Not Found" + id)));
		if(op.isPresent()) {
			dao.deleteById(id);
		}
		return op.get();
	}
	
	public ResponseEntity<?> deleteAll() {
		dao.deleteAll();
		return new ResponseEntity<>(HttpStatus.GONE);
	}
}
