package in.samarth.controller;

import in.samarth.entity.Student;
import in.samarth.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        studentService.createStudent(student);
        return ResponseEntity.status(201).body(student);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable("id") Long id){
        Student std = studentService.getStudent(id);
        if(std == null){
            return ResponseEntity.status(404).body(null);
        }
        return ResponseEntity.status(200).body(std);
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Student>> getAll(){
        List<Student> st = studentService.getAllStudents();
        if(st.isEmpty()){
            return ResponseEntity.status(404).body(new ArrayList<>());
        }

        return ResponseEntity.status(200).body(st);

    }
}
