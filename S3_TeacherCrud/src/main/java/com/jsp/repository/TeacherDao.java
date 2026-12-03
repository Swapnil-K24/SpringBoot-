package com.jsp.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Teacher;

@Repository
public interface TeacherDao extends CrudRepository<Teacher, Integer>{

}
