package com.jsp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.entity.StudentCourse;
import com.jsp.entity.StudentCourseId;

@Repository
public interface StudentDao extends JpaRepository<StudentCourse, StudentCourseId>{

}
