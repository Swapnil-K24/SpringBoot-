package com.jsp.entity;
import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
public class Organization {
	@Id
	@GeneratedValue(generator = "org_id")
	@GenericGenerator(name = "org_id", strategy = "com.jsp.config.CustomConfiguration")
	private String id;
	private String name;
	private String industry;
	private int estYear;
	private long empCount;

	@CreationTimestamp
	@Column(updatable = false)
	private LocalDate dateCreated;
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDate dataUpdated;
	public Organization() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getIndustry() {
		return industry;
	}
	public void setIndustry(String industry) {
		this.industry = industry;
	}
	public int getEstYear() {
		return estYear;
	}
	public void setEstYear(int estYear) {
		this.estYear = estYear;
	}
	public long getEmpCount() {
		return empCount;
	}
	public void setEmpCount(long empCount) {
		this.empCount = empCount;
	}
	public LocalDate getDateCreated() {
		return dateCreated;
	}
	public void setDateCreated(LocalDate dateCreated) {
		this.dateCreated = dateCreated;
	}
	public LocalDate getDataUpdated() {
		return dataUpdated;
	}
	public void setDataUpdated(LocalDate dataUpdated) {
		this.dataUpdated = dataUpdated;
	}
	
	
	
}
