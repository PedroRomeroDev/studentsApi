package PedroRomeroDev.studentsApi.controller;

import PedroRomeroDev.studentsApi.model.Student;
import PedroRomeroDev.studentsApi.repository.StudentRepository;
import PedroRomeroDev.studentsApi.service.StudentService;
import org.springframework.data.domain.Example;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student save (@RequestBody Student student) {
        return studentService.save(student);
    }

    //    @GetMapping("/{id}")
    //    public Student searchById(@PathVariable String id) {
    //        return studentRepository.findById(id).orElse(null);
    //    }
    //
    //    @DeleteMapping("/{id}")
    //    public void delete (@PathVariable String id) {
    //        studentRepository.deleteById(id);
    //    }
    //
    //    @PutMapping("/{id}")
    //    public void update (@PathVariable String id, @RequestBody Student student) {
    //        student.setId(id);
    //        studentRepository.save(student);
    //    }
    //
    //    @GetMapping
    //    public List <Student> search (
    //            @RequestParam(name = "name", required = false) String name,
    //            @RequestParam(name = "cpf", required = false) String cpf,
    //            @RequestParam(name = "age", required = false) Integer age
    //    ){
    //
    //        Student filtro = new Student();
    //        if(name != null && !name.isBlank()) filtro.setNome(name);
    //        if(cpf != null && !cpf.isBlank()) filtro.setCpf(cpf);
    //        if(age != null && age != 0) filtro.setIdade(age);
    //
    //        return studentRepository.findAll(Example.of(filtro));
    //    }

}
