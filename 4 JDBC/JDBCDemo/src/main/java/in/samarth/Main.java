package in.samarth;


import in.samarth.model.Student;
import in.samarth.repository.StudentRepository;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args)
    throws SQLException {

        StudentRepository studentRepository = new StudentRepository();

        // studentRepository.getAllStudents();
        // studentRepository.deleteStudentById(9);
        // studentRepository.createStudent(new Student("sample name", "abc@gmail.com", 00));
        // studentRepository.updateUser();
        // studentRepository.getUserById();

    }
}


