package com.jsp.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Employee;

@Repository
public interface EmployeeDao extends CrudRepository<Employee, String>{

}
