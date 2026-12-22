package in.learning.springJDBC.service;

import in.learning.springJDBC.dto.Student;
import in.learning.springJDBC.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;


    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // <------------------------------ CreateStudent --------------------------------->

    public Student createStudent(Student student) throws SQLException {
        return studentRepository.createStudent(student);
    }

    // <------------------------------ UpdateStudent --------------------------------->

    public Student updateStudent(Student student) throws SQLException {

        return studentRepository.updateStudent(student);
    }

    // <------------------------------ GetStudentById --------------------------------->


    public Student getStudentById(long id) throws SQLException {
        return studentRepository.getStudentById(id);
    }

    // <------------------------------ GetAllStudent --------------------------------->


    public List<Student> getAllStudents() throws SQLException {
        return studentRepository.getAllStudents();
    }

    // <------------------------------ DeleteStudentById --------------------------------->


    public Boolean deleteStudentById(long id) throws SQLException {
        return studentRepository.deleteStudentById(id);
    }

}
