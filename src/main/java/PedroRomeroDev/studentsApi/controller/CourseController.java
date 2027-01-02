package PedroRomeroDev.studentsApi.controller;

import PedroRomeroDev.studentsApi.model.Course;
import PedroRomeroDev.studentsApi.service.CourseService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController (CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public Course save (@RequestBody Course course) {
        return courseService.save(course);
    }

}
