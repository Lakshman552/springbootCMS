package com.mvc.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "registration")
public class Registration {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "registration_id")
	private Integer registrationId;
	@ManyToOne
	@JoinColumn(name = "student_id")
	private Student student;
	@ManyToOne
	@JoinColumn(name = "course_id")
	private Course course;
	@Column(name = "registration_date")
	private LocalDate registrationDate;

	@PrePersist
	void beforeSave() {
		if (registrationDate == null)
			registrationDate = LocalDate.now();
	}

	public Integer getRegistrationId() {
		return registrationId;
	}

	public void setRegistrationId(Integer v) {
		registrationId = v;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student v) {
		student = v;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course v) {
		course = v;
	}

	public LocalDate getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(LocalDate v) {
		registrationDate = v;
	}

	public Integer getStudentId() {
		return student == null ? null : student.getId();
	}

	public Integer getCourseId() {
		return course == null ? null : course.getCourseId();
	}

	public String getStudentName() {
		return student == null ? "" : student.getName();
	}

	public String getStudentEmail() {
		return student == null ? "" : student.getEmail();
	}

	public String getCourseName() {
		return course == null ? "" : course.getCourseName();
	}

	public String getDuration() {
		return course == null ? "" : course.getDuration();
	}

	public double getFees() {
		return course == null ? 0 : course.getFees();
	}
}
