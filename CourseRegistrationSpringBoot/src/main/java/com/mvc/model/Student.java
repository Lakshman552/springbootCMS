package com.mvc.model;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	@Column(unique = true)
	private String email;
	private String password;
	private String mobile;
	private String department;

	public Integer getId() {
		return id;
	}

	public void setId(Integer v) {
		id = v;
	}

	public String getName() {
		return name;
	}

	public void setName(String v) {
		name = v;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String v) {
		email = v;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String v) {
		password = v;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String v) {
		mobile = v;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String v) {
		department = v;
	}
}
