package in.learning.springJDBC.controller;

import in.learning.springJDBC.dto.Student;
import in.learning.springJDBC.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/in/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(
            @RequestBody Student student
    ) throws SQLException {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentService.createStudent(student));
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents()
            throws SQLException {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable long id
    ) throws SQLException {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.getStudentById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(
            @PathVariable long id
    ) throws SQLException {

        studentService.deleteStudentById(id);

        return ResponseEntity
                .noContent()
                .build();
    }

    @PutMapping
    public ResponseEntity<Student> updateStudentById(
            @RequestBody Student student
    ) throws SQLException {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.updateStudent(student));
    }
}