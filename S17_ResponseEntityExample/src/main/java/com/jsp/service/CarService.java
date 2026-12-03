package com.jsp.service;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.dao.CarDao;
import com.jsp.entity.Car;
import com.jsp.exception.CarNotFoundException;
import com.jsp.exception.IdNotFoundException;

@Service
public class CarService {
	@Autowired
	CarDao dao;
	
	public Car save(Car c) {
		Car s = dao.save(c);
		return s;
	}
	
	public List<Car> saveAll(List<Car> c) {
		List<Car> all = dao.saveAll(c);
		return all;
	}
	
	public Car read(String id) {
		Supplier s = () -> new CarNotFoundException("Car not exists - " + id);
		return dao.findById(id).orElseThrow(s);
	}
	
	public List<Car> readAll() {
		List<Car> all = dao.findAll();
		return all;
	}
	
	public Car update(Car c, String id) {
		Car cc = dao.findById(id).orElseThrow(()->new IdNotFoundException("Id not exists - " + id));
		Optional<Car> op = Optional.ofNullable(cc);
		if(op.isPresent()) {
			Car car = op.get();
			car.setName(c.getName());
			car.setCc(c.getCc());
			car.setColor(c.getColor());
			car.setPrice(c.getPrice());
			
			dao.save(car);
			return car;
		}
		return null;
	}
	
	public Car delete(String id) {
		Car c = dao.findById(id).orElseThrow(()-> new IdNotFoundException("Id not exists - " + id));
		Optional<Car> op = Optional.ofNullable(c);
		if(op.isPresent()) {
			dao.deleteById(id);
		}
		return op.get();
	}	
	
}
