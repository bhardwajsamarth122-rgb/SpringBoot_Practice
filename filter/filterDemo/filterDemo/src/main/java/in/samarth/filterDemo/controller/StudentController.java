package in.samarth.filterDemo.controller;

import in.samarth.filterDemo.dto.Student;
import in.samarth.filterDemo.dto.StudentResponseDto;
import in.samarth.filterDemo.service.StudentService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody Student student) {
        StudentResponseDto studentResponse = studentService.createStudent(student);
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(studentResponse);
    }
}
