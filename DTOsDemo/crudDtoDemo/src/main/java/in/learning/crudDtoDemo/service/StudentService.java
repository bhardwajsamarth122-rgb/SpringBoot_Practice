package in.learning.crudDtoDemo.service;

import in.learning.crudDtoDemo.dto.StudentRequestDTO;
import in.learning.crudDtoDemo.entity.Student;
import in.learning.crudDtoDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(StudentRequestDTO studentRequestDTO) {

        return studentRepository.save(studentRequestDTO);
    }
}
