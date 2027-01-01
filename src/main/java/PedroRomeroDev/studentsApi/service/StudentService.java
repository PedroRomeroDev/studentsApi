package PedroRomeroDev.studentsApi.service;

import PedroRomeroDev.studentsApi.exception.InvalidAgeException;
import PedroRomeroDev.studentsApi.model.Student;
import PedroRomeroDev.studentsApi.repository.StudentRepository;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class StudentService {

    private void validateAge(Student student) {
        if (student.getIdade() < 16) {
            throw new InvalidAgeException("Students must be 16 years of age or older to register.");
        }
    }

    private final StudentRepository studentRepository;

    public StudentService (StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student save (Student student) {
        validateAge(student);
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
        validateAge(student);
        student.setId(id);
        studentRepository.save(student);
    }

    public List<Student> search (String name, String cpf, Integer age) {
        Student filtro = new Student();
        if(name != null && !name.isBlank()) filtro.setNome(name);
        if(cpf != null && !cpf.isBlank()) filtro.setCpf(cpf);
        if(age != null && age != 0) filtro.setIdade(age);

        return studentRepository.findAll(Example.of(filtro));
    }
    
}
