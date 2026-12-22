package in.learning.SpringDataJPA.service;

import in.learning.SpringDataJPA.dto.Student;
import in.learning.SpringDataJPA.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final Logger log  = LoggerFactory.getLogger(StudentService.class);

    @Autowired
    private StudentRepository studentRepository;

    public void createAll(List<Student> students) {
        studentRepository.saveAll(students);
    }

    public void createStudent( Student student) {
        studentRepository.save(student);
    }

    public Student fetchStudentById(Long id) {
        Optional<Student> student =  studentRepository.findById(id);
        if(student.isEmpty()){
            log.info("\n Student with id '{}' is not present", id);
            return null;
        }
        return student.get();
    }

    public List<Student> fetchAllStudent() {
        return studentRepository.findAll();
    }

    public void deleteAll() {
        long count = studentRepository.count();
        if(count == 0L) {
            log.info("Nothing to Delete");
            return;
        }
        studentRepository.deleteAll();
    }

    public boolean update(Student student, Long id) {

        Optional<Student> optional = studentRepository.findById(id);

        if (optional.isEmpty()) {
            return false;
        }

        Student existing = optional.get();

        existing.setName(student.getName());
        existing.setAge(student.getAge());
        existing.setEmail(student.getEmail());

        studentRepository.save(existing);

        return true;
    }

    public Student findByEmail(String email) {
        Optional<Student> option = studentRepository.findByEmail(email);
        return option.orElse(null);
    }

    public List<Student> findAllUnException(String email, String name) {
        return studentRepository.findAllUnException(email, name);
    }

    public List<Student> findAll() {
        Sort sort = Sort.by("name");
        return studentRepository.findAll(sort);
    }
}
