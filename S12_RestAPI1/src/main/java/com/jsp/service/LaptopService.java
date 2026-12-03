 package com.jsp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.dao.LaptopDao;
import com.jsp.entity.Laptop;

@Service
public class LaptopService {
	@Autowired
	LaptopDao dao;
	
	
	public Laptop save(Laptop l) {
		Laptop l1 = dao.save(l);
		return l1;
	}

	public List<Laptop> saveAll(List<Laptop> l) {
		List<Laptop> l1 = dao.saveAll(l);
		return l1;
	}
	
	public List<Laptop> read() {
		List<Laptop> l1 = dao.findAll();
		return l1;
	}

	public Laptop update(String id, Laptop lap) {
		Optional<Laptop> op = dao.findById(id);
		if(op.isPresent()) {
			Laptop l = op.get();
			System.out.println(l);
			l.setName(lap.getName());
			l.setPrice(lap.getPrice());
			l.setRam(lap.getRam());
			l.setRom(lap.getRom());
			
			dao.save(l);
			return l;
		}
		return null;
	}
	
	public Laptop deleteById(String id) {
		Optional<Laptop> op = dao.findById(id);
		if(op.isPresent()) {
			dao.deleteById(id);			
		}
		return op.get();
	}
	
	public void deleteAll() {
		dao.deleteAll();
	}
}

