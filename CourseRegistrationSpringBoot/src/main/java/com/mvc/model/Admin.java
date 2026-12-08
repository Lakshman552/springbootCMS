package com.mvc.model;

import jakarta.persistence.*;

@Entity
@Table(name = "admins")
public class Admin {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "admin_id")
	private Integer adminId;
	@Column(name = "admin_name")
	private String adminName;
	private String username;
	private String password;

	public Integer getAdminId() {
		return adminId;
	}

	public void setAdminId(Integer v) {
		adminId = v;
	}

	public String getAdminName() {
		return adminName;
	}

	public void setAdminName(String v) {
		adminName = v;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String v) {
		username = v;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String v) {
		password = v;
	}
}
