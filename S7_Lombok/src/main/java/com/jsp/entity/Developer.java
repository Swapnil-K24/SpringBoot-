package com.jsp.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "developer_lombok")
public class Developer {
	@Id
	private Integer id;
	private String name;
	private Double salary;
	
	public Developer() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Developer(Integer id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDate dateCreated;
	
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDate dateUpdated;
}
