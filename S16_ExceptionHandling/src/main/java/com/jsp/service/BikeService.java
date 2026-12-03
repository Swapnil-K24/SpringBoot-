package com.jsp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.dao.BikeDao;
import com.jsp.entity.Bike;
import com.jsp.exception.BikeNotFoundException;
import com.jsp.exception.IdNotFoundException;

@Service
public class BikeService {
	@Autowired
	BikeDao dao;
	
	public Bike insert(Bike b) {
		Bike save = dao.save(b);
		return save;
	}
	
	public List<Bike> insertall(List<Bike> b) {
		List<Bike> all = dao.saveAll(b);
		return all;
	}
	
	public Bike read(String id) {
		Optional<Bike> op = Optional.of(dao.findById(id).orElseThrow(()->new BikeNotFoundException("Bike not exists...")));
		if(op.isPresent()) {
			Bike bike = op.get();
			return bike;
		}
		return null;
	}
	
	public Bike getByName(String name) {
		return dao.findByName(name);
	}
	
	public List<Bike> readall() {
		List<Bike> all = dao.findAll();
		return all;
	}
	
	public Bike update(Bike b, String id) {
		Optional<Bike> op = Optional.of(dao.findById(id).orElseThrow(()->new BikeNotFoundException("Bike not exists...")));
		if(op.isPresent()) {
			Bike bi = op.get();
			bi.setName(b.getName());
			bi.setPrice(b.getPrice());
			
			dao.save(bi);
			return bi;
		}
		return null;
	}
	
	public Bike delete(Bike b, String id) {
		Optional<Bike> op = Optional.of(dao.findById(id).orElseThrow(()->new IdNotFoundException("Id not exists.." + id)));
		if(op.isPresent()) {
			dao.delete(b);
		}
		return op.get();
	}
	
	public void deleteAll() {
		dao.deleteAll();
	}
}
