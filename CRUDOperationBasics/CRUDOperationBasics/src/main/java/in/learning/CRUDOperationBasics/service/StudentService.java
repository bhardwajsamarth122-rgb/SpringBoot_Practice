package in.learning.CRUDOperationBasics.service;

import in.learning.CRUDOperationBasics.entity.Student;
import in.learning.CRUDOperationBasics.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq){
        Student studentResp = studentRepository.saveStudent(studentReq);
        return studentResp;
    }

}
