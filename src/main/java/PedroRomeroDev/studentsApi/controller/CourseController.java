package PedroRomeroDev.studentsApi.controller;

import PedroRomeroDev.studentsApi.model.Course;
import PedroRomeroDev.studentsApi.service.CourseService;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/{id}")
    public Course searchById (@PathVariable String id) {
        return courseService.searchById(id);
    }

}
