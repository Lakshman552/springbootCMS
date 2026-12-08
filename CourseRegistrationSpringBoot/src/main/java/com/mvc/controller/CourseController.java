package com.mvc.controller;

import com.mvc.model.Course;
import com.mvc.repository.CourseRepository;
import com.mvc.repository.RegistrationRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CourseController {
	private final CourseRepository courses;
	private final RegistrationRepository registrations;

	public CourseController(CourseRepository c, RegistrationRepository r) {
		courses = c;
		registrations = r;
	}

	private boolean admin(HttpSession s) {
		return s.getAttribute("admin") != null;
	}

	@GetMapping("/courses")
	public String courses(HttpSession s, Model m) {
		if (s.getAttribute("student") == null)
			return "redirect:/login";
		m.addAttribute("courses", courses.findAll());
		return "courses";
	}

	@GetMapping("/admin/courses")
	public String manage(HttpSession s, Model m) {
		if (!admin(s))
			return "redirect:/admin/login";
		m.addAttribute("courses", courses.findAll());
		return "manage-courses";
	}

	@GetMapping("/admin/courses/add")
	public String addPage(HttpSession s) {
		return admin(s) ? "add-course" : "redirect:/admin/login";
	}

	@PostMapping("/admin/courses/add")
	public String add(@ModelAttribute Course c, HttpSession s) {
		if (!admin(s))
			return "redirect:/admin/login";
		courses.save(c);
		return "redirect:/admin/courses";
	}

	@GetMapping("/admin/courses/edit/{id}")
	public String editPage(@PathVariable Integer id, HttpSession s, Model m) {
		if (!admin(s))
			return "redirect:/admin/login";
		m.addAttribute("course", courses.findById(id).orElseThrow());
		return "edit-course";
	}

	@PostMapping("/admin/courses/edit/{id}")
	public String edit(@PathVariable Integer id, @ModelAttribute Course c, HttpSession s) {
		if (!admin(s))
			return "redirect:/admin/login";
		c.setCourseId(id);
		courses.save(c);
		return "redirect:/admin/courses";
	}

	@PostMapping("/admin/courses/delete/{id}")
	public String delete(@PathVariable Integer id, HttpSession s) {
		if (!admin(s))
			return "redirect:/admin/login";
		if (!registrations.existsByCourse_CourseId(id))
			courses.deleteById(id);
		return "redirect:/admin/courses";
	}
}
