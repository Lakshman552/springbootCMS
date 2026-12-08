package com.mvc.controller;

import com.mvc.model.*;
import com.mvc.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegistrationController {
	private final RegistrationRepository registrations;
	private final CourseRepository courses;
	private final StudentRepository students;

	public RegistrationController(RegistrationRepository r, CourseRepository c, StudentRepository s) {
		registrations = r;
		courses = c;
		students = s;
	}

	@PostMapping("/enroll/{id}")
	public String enroll(@PathVariable Integer id, HttpSession session) {
		Student student = (Student) session.getAttribute("student");
		if (student == null)
			return "redirect:/login";
		Course course = courses.findById(id).orElse(null);
		if (course != null && !registrations.existsByStudent_IdAndCourse_CourseId(student.getId(), id)) {
			Registration r = new Registration();
			r.setStudent(student);
			r.setCourse(course);
			registrations.save(r);
		}
		return "redirect:/myregistrations";
	}

	@GetMapping("/myregistrations")
	public String mine(HttpSession s, Model m) {
		Student st = (Student) s.getAttribute("student");
		if (st == null)
			return "redirect:/login";
		m.addAttribute("registrations", registrations.findByStudent_Id(st.getId()));
		return "myregistrations";
	}

	@PostMapping("/myregistrations/delete/{id}")
	public String cancel(@PathVariable Integer id, HttpSession s) {
		Student st = (Student) s.getAttribute("student");
		if (st == null)
			return "redirect:/login";
		registrations.findById(id).filter(r -> r.getStudentId().equals(st.getId())).ifPresent(registrations::delete);
		return "redirect:/myregistrations";
	}
}
