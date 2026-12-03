package com.jsp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Car;

@Repository
public interface CarDao extends JpaRepository<Car, String>{

	
}
