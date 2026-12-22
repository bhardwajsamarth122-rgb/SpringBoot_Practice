package in.learning.AOPdemo.service;

import in.learning.AOPdemo.Repository.StudentRepository;
import in.learning.AOPdemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @Override
    public  void  createStudent(Student student){
        studentRepository.createStudent(student);
    }
}
