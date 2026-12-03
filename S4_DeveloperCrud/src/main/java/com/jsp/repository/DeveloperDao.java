package com.jsp.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Developer;

@Repository
public interface DeveloperDao extends CrudRepository<Developer, Integer>{

}
