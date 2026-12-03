package com.jsp.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Laptop;

@Repository
public interface LaptopDao extends CrudRepository<Laptop, Integer> {
	
	List<Laptop> findByName(String name);
	List<Laptop> findByPriceGreaterThan(double price);
	List<Laptop> findByNameStartingWith(char ch);
	List<Laptop> findByNameEndingWith(char ch);
	List<Laptop> findByNameEquals(String name);
	List<Laptop> findByNameIgnoreCase(String name);
	List<Laptop> findByNameLike(String ch);
	List<Laptop> findByNameNotLike(String ch);
	List<Laptop> findByPriceIsNull();
	List<Laptop> findByPriceIsNotNull();
}
