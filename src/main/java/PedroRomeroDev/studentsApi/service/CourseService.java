package PedroRomeroDev.studentsApi.service;

import PedroRomeroDev.studentsApi.model.Course;
import PedroRomeroDev.studentsApi.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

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

    public Course searchById (String id) { return courseRepository.findById(id).orElse(null); }
}
