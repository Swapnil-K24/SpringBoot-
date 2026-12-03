package com.jsp.entity;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "custom_generation")
public class Employee {
	@Id
	@GeneratedValue(generator = "emp_id")
	@GenericGenerator(name = "emp_id", strategy = "com.jsp.config.MyCustomIdGeneration")
	private String id;
	private String designation;
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(String id, String designation) {
		super();
		this.id = id;
		this.designation = designation;
	}

	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", designation=" + designation + "]";
	}
}
