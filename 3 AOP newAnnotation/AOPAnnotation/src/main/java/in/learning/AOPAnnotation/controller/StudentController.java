package in.learning.AOPAnnotation.controller;

import in.learning.AOPAnnotation.dto.Student;
import in.learning.AOPAnnotation.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<String> saveStudent(@RequestBody Student student) {
        String s = studentService.saveStudent(student);
        return ResponseEntity.ok(s);
    }

    @GetMapping
    public void getStudent() {
        studentService.getStudent();
    }

}
