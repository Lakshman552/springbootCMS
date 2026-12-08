package com.mvc.controller;

import com.mvc.model.*;
import com.mvc.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
	private final AdminRepository admins;
	private final StudentRepository students;
	private final CourseRepository courses;
	private final RegistrationRepository registrations;

	public AdminController(AdminRepository a, StudentRepository s, CourseRepository c, RegistrationRepository r) {
		admins = a;
		students = s;
		courses = c;
		registrations = r;
	}

	private boolean logged(HttpSession s) {
		return s.getAttribute("admin") != null;
	}

	@GetMapping("/login")
	public String loginPage() {
		return "admin-login";
	}

	@PostMapping("/login")
	public String login(@RequestParam String username, @RequestParam String password, HttpSession s, Model m) {
		return admins.findByUsernameAndPassword(username, password).map(a -> {
			s.setAttribute("admin", a);
			return "redirect:/admin/dashboard";
		}).orElseGet(() -> {
			m.addAttribute("error", "Invalid admin username or password. Check the admins table.");
			return "admin-login";
		});
	}

	@GetMapping("/dashboard")
	public String dashboard(HttpSession s, Model m) {
		if (!logged(s))
			return "redirect:/admin/login";
		m.addAttribute("studentCount", students.count());
		m.addAttribute("courseCount", courses.count());
		m.addAttribute("registrationCount", registrations.count());
		return "admin-dashboard";
	}

	@GetMapping("/students")
	public String studentList(HttpSession s, Model m) {
		if (!logged(s))
			return "redirect:/admin/login";
		m.addAttribute("students", students.findAll());
		return "manage-students";
	}

	@GetMapping("/students/edit/{id}")
	public String studentEditPage(@PathVariable Integer id, HttpSession s, Model m) {
		if (!logged(s))
			return "redirect:/admin/login";
		m.addAttribute("student", students.findById(id).orElseThrow());
		return "edit-student";
	}

	@PostMapping("/students/edit/{id}")
	public String studentEdit(@PathVariable Integer id, @ModelAttribute Student st, HttpSession s) {
		if (!logged(s))
			return "redirect:/admin/login";
		st.setId(id);
		students.save(st);
		return "redirect:/admin/students";
	}

	@PostMapping("/students/delete/{id}")
	public String studentDelete(@PathVariable Integer id, HttpSession s) {
		if (!logged(s))
			return "redirect:/admin/login";
		registrations.deleteAll(registrations.findByStudent_Id(id));
		students.deleteById(id);
		return "redirect:/admin/students";
	}

	@GetMapping("/registrations")
	public String allRegistrations(HttpSession s, Model m) {
		if (!logged(s))
			return "redirect:/admin/login";
		m.addAttribute("registrations", registrations.findAll());
		return "admin-registrations";
	}

	@PostMapping("/registrations/delete/{id}")
	public String deleteRegistration(@PathVariable Integer id, HttpSession s) {
		if (!logged(s))
			return "redirect:/admin/login";
		registrations.deleteById(id);
		return "redirect:/admin/registrations";
	}

	@GetMapping("/logout")
	public String logout(HttpSession s) {
		s.removeAttribute("admin");
		return "redirect:/admin/login";
	}
}
