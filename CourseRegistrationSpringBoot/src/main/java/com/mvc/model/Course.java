package com.mvc.model;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "course_id")
	private Integer courseId;
	@Column(name = "course_name")
	private String courseName;
	private String duration;
	private double fees;

	public Integer getCourseId() {
		return courseId;
	}

	public void setCourseId(Integer v) {
		courseId = v;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String v) {
		courseName = v;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String v) {
		duration = v;
	}

	public double getFees() {
		return fees;
	}

	public void setFees(double v) {
		fees = v;
	}
}
