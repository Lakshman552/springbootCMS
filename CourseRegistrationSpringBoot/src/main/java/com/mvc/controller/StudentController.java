package com.mvc.controller;

import com.mvc.model.Student;
import com.mvc.repository.StudentRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {
	private final StudentRepository students;

	public StudentController(StudentRepository students) {
		this.students = students;
	}

	@GetMapping("/")
	public String home() {
		return "index";
	}

	@GetMapping("/register")
	public String registerPage() {
		return "register";
	}

	@PostMapping("/register")
	public String register(@ModelAttribute Student student, Model model) {
		if (student.getName() == null || student.getEmail() == null || student.getPassword() == null
				|| student.getMobile() == null || student.getDepartment() == null) {
			model.addAttribute("error", "Please complete all fields.");
			return "register";
		}
		if (students.existsByEmail(student.getEmail())) {
			model.addAttribute("error", "Email is already registered.");
			return "register";
		}
		students.save(student);
		return "redirect:/login?registered";
	}

	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}

	@PostMapping("/login")
	public String login(@RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
		return students.findByEmailAndPassword(email, password).map(s -> {
			session.setAttribute("student", s);
			return "redirect:/dashboard";
		}).orElseGet(() -> {
			model.addAttribute("error", "Invalid email or password.");
			return "login";
		});
	}

	@GetMapping("/dashboard")
	public String dashboard(HttpSession session) {
		return session.getAttribute("student") == null ? "redirect:/login" : "dashboard";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.removeAttribute("student");
		return "redirect:/";
	}
}
