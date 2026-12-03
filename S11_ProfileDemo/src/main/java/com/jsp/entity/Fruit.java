package com.jsp.entity;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Fruit {
	@Id
	@GeneratedValue(generator = "fruit_id_seq")
	@GenericGenerator(name = "fruit_id_seq", strategy = "com.jsp.config.MyCustomGeneration")
	private String id;
	private String name;
	private String color;
		
	public Fruit(String name, String color) {
		super();
		this.name = name;
		this.color = color;
	}
	
}
