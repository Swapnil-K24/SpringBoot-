package com.jsp.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public class StudentCourseId implements Serializable{
	private String subject;
	private String batch;
	private int attendence;
	private int totalClasses;
	public StudentCourseId() {
		super();
		// TODO Auto-generated constructor stub
	}
	public StudentCourseId(String subject, String batch, int attendence, int totalClasses) {
		super();
		this.subject = subject;
		this.batch = batch;
		this.attendence = attendence;
		this.totalClasses = totalClasses;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getBatch() {
		return batch;
	}
	public void setBatch(String batch) {
		this.batch = batch;
	}
	public int getAttendence() {
		return attendence;
	}
	public void setAttendence(int attendence) {
		this.attendence = attendence;
	}
	public int getTotalClasses() {
		return totalClasses;
	}
	public void setTotalClasses(int totalClasses) {
		this.totalClasses = totalClasses;
	}
	@Override
	public int hashCode() {
		return Objects.hash(attendence, batch, subject, totalClasses);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StudentCourseId other = (StudentCourseId) obj;
		return attendence == other.attendence && Objects.equals(batch, other.batch)
				&& Objects.equals(subject, other.subject) && totalClasses == other.totalClasses;
	}
		
}
