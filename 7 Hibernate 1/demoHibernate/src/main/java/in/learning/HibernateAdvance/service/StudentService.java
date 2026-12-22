package in.learning.HibernateAdvance.service;

import in.learning.HibernateAdvance.dto.Student;
import in.learning.HibernateAdvance.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final Logger log = LoggerFactory.getLogger(StudentService.class);

    @Autowired
    private StudentRepository studentRepository;

    @Transactional
    public void save(Student student) {
        studentRepository.save(student);
    }

    @Transactional
    public Student fingById(long id) {
        return studentRepository.findById(id);
    }

    @Transactional
    public void update(Student student, long id) {
        log.info("Updating Student : {}", student.getName());
       
        Student student1 = studentRepository.findById(id);
        student1.setName(student.getName());
        student1.setAge(student.getAge());
        student1.setEmail(student.getEmail());
    }

    @Transactional
    public void delete(long id) {
        Student student = studentRepository.findById(id);
        log.info("Delete Query is going to be executed for ( id : {} and Name : {} )", student.getId(), student.getName());
        studentRepository.delete(student);
    }


}
