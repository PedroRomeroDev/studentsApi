package PedroRomeroDev.studentsApi.repository;

import PedroRomeroDev.studentsApi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository <Student, String> {}
