package com.jsp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Developer;

@Repository
public interface DeveloperDao extends JpaRepository<Developer, Integer>{
	
}
