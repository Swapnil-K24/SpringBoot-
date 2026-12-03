package com.jsp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Bike;
import java.util.List;


@Repository
public interface BikeDao extends JpaRepository<Bike, String>{
	public Bike findByName(String name);
}

