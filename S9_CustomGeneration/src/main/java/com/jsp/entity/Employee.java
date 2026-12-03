package com.jsp.entity;


import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "custom_generation_2")
@Data
public class Employee {
	@Id
	@GeneratedValue(generator = "emp_id")
	@GenericGenerator(name = "emp_id", strategy = "com.jsp.config.MyCustomGeneration")
	private String id;
	private String name;
	
	
	public Employee(String name) {
		super();
		this.name = name;
	}
		
}
