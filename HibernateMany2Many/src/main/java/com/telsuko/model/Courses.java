package com.telsuko.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Courses {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer CourseId;
	
	private String CourseName;
	
	private Integer CouseCost;

	public Integer getCourseId() {
		return CourseId;
	}

	public void setCourseId(Integer courseId) {
		CourseId = courseId;
	}

	public String getCourseName() {
		return CourseName;
	}

	public void setCourseName(String courseName) {
		CourseName = courseName;
	}

	public Integer getCouseCost() {
		return CouseCost;
	}

	public void setCouseCost(Integer couseCost) {
		CouseCost = couseCost;
	}

	@Override
	public String toString() {
		return "Courses [CourseId=" + CourseId + ", CourseName=" + CourseName + ", CouseCost=" + CouseCost + "]";
	}
	
	
}
