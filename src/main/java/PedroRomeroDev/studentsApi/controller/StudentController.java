package PedroRomeroDev.studentsApi.controller;

import PedroRomeroDev.studentsApi.model.Student;
import PedroRomeroDev.studentsApi.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping
    public Student save (@RequestBody Student student) {
        student.setId(UUID.randomUUID().toString());
        studentRepository.save(student);
        return student;
    }

    @GetMapping("/{id}")
    public Student searchById(@PathVariable String id) {
        return studentRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete (@PathVariable String id) {
        studentRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void update (@PathVariable String id, @RequestBody Student student) {
        student.setId(id);
        studentRepository.save(student);
    }
}
