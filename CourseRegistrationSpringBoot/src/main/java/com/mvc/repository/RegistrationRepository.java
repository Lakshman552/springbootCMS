package com.mvc.repository;

import com.mvc.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Integer> {
	List<Registration> findByStudent_Id(Integer id);

	boolean existsByStudent_IdAndCourse_CourseId(Integer studentId, Integer courseId);

	boolean existsByCourse_CourseId(Integer courseId);
}
