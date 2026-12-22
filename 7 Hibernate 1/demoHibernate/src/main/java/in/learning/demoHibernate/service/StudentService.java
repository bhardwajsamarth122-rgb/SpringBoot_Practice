package in.learning.demoHibernate.service;

import in.learning.demoHibernate.dto.Student;
import in.learning.demoHibernate.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private  StudentRepository studentRepository;

    @Transactional
    public void save(Student student){
        studentRepository.save(student);
    }

    @Transactional
    public Student fingById(long id){
        return studentRepository.findById(id);
    }

    @Transactional
    public void update(Student student, long id) {
        Student student1 = studentRepository.findById(id);
        student1.setName(student.getName());
        student1.setAge(student.getAge());
        student1.setEmail(student.getEmail());

    }

    @Transactional
    public void delete(long id) {
        Student student = studentRepository.findById(id);
        studentRepository.delete(student);
    }


}
