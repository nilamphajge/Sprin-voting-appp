package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Students") 
public class Student {
	
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name= "student_id")
	private Integer id;
	
	@Column(name= "student_name")
	private String studentName;
	
	@Column(name= "has_voted")
	private boolean hasVote;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public boolean isHasVote() {
		return hasVote;
	}

	public void setHasVote(boolean hasVote) {
		this.hasVote = hasVote;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", studentName=" + studentName + ", hasVote=" + hasVote + "]";
	}
	

	

}
