package com.jsp.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Student;

@Repository
public interface StudentDao extends CrudRepository<Student, Integer>{
	
}
