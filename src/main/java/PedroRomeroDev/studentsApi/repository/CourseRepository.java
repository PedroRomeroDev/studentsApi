package PedroRomeroDev.studentsApi.repository;

import PedroRomeroDev.studentsApi.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository <Course, String> {}
