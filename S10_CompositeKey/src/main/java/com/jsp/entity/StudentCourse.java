package com.jsp.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "composite_key")
public class StudentCourse {
	@EmbeddedId
	private StudentCourseId sId;
	private int studentId;
	public StudentCourse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public StudentCourse(StudentCourseId sId, int studentId) {
		super();
		this.sId = sId;
		this.studentId = studentId;
	}
		
}
