package com.jsp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.dao.PersonDao;
import com.jsp.entity.Person;

@Service
public class PersonService {
	@Autowired
	PersonDao dao;
	
	public Person save(Person p) {
		Person s = dao.save(p);
		return s;
	}
	
	public List<Person> saveAll(List<Person> p) {
		List<Person> l = dao.saveAll(p);
		return l;
	}
	
	public List<Person> read() {
		List<Person> l = dao.findAll();
		return l;
	}
	
	
	public Person update(String id, Person per) {
		Optional<Person> op = dao.findById(id);
		if(op.isPresent()) {
			Person p = op.get();
			p.setAddress(per.getAddress());
			p.setAge(per.getAge());
			p.setName(per.getName());
			p.setPhone(per.getPhone());
			
			dao.save(p);
			return p;
		}
		return null;
	}
	
	public Person deleById(String id) {
		Optional<Person> op = dao.findById(id);
		if(op.isPresent()) {
			dao.deleteById(id);
		}
		return op.get();
	}
	
	public void deleteAll() {
		dao.deleteAll();
	}
}

