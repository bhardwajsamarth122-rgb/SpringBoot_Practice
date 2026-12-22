package in.learning.crudDtoDemo.controller;

import in.learning.crudDtoDemo.dto.StudentRequestDTO;
import in.learning.crudDtoDemo.entity.Student;
import in.learning.crudDtoDemo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/students")
public class StudentController {

    public StudentService studentService;

    public StudentController (StudentService studentService) {
        this.studentService = studentService;
    }

    public ResponseEntity<Student> create(@RequestBody
                                          StudentRequestDTO studentRequestDTO){
        Student studentResponse =  studentService.createStudent(studentRequestDTO);
        return ResponseEntity.status(201).body(studentResponse);
    }
}
