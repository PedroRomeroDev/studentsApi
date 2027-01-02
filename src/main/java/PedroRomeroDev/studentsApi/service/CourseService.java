package PedroRomeroDev.studentsApi.service;

import PedroRomeroDev.studentsApi.model.Course;
import PedroRomeroDev.studentsApi.repository.CourseRepository;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) { this.courseRepository = courseRepository; }
    
}
