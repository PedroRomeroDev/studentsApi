package PedroRomeroDev.studentsApi.service;

import PedroRomeroDev.studentsApi.model.Student;
import PedroRomeroDev.studentsApi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.UUID;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService (StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student save (Student student) {
        student.setId(UUID.randomUUID().toString());
        studentRepository.save(student);
        return student;
    }

    public Student searchById(String id) {
        return studentRepository.findById(id).orElse(null);
    }

    public void delete (String id) {
        studentRepository.deleteById(id);
    }

    public void update (String id, Student student) {
        student.setId(id);
        studentRepository.save(student);
    }
    
}
