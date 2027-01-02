package PedroRomeroDev.studentsApi.service;

import PedroRomeroDev.studentsApi.model.Course;
import PedroRomeroDev.studentsApi.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) { this.courseRepository = courseRepository; }

    public Course save (Course course) {
        course.setId(UUID.randomUUID().toString());
        courseRepository.save(course);
        return course;
    }
}
