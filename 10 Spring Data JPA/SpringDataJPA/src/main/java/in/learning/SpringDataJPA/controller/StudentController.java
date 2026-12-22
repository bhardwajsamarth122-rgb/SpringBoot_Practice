package in.learning.SpringDataJPA.controller;

import in.learning.SpringDataJPA.dto.Student;
import in.learning.SpringDataJPA.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final Logger log =  LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<String> createAll(
            @RequestBody List<Student> students
    ) {
        studentService.createAll(students);
        return ResponseEntity.status(201).body("All Students Saved");
    }

    @PostMapping("/single")
    public ResponseEntity<String> createStudent(
            @RequestBody Student student
    ) {
        studentService.createStudent(student);
        return ResponseEntity.ok("Done");
    }

    @GetMapping("/{id:\\d+}")
    public ResponseEntity<Student> fetchStudentById(
            @PathVariable  Long id
    ) {
        Student student = studentService.fetchStudentById(id);
        if(student == null) {
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.ok(student);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        List<Student> students = studentService.fetchAllStudent();
        if(students.isEmpty()){
            log.info("\n No Student Found");
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.ok(students);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteAll() {
        studentService.deleteAll();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(
            @RequestBody Student student, @PathVariable Long id
    ) {
        boolean ans = studentService.update(student, id);
        if(!ans) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok("update Successful");
    }

    @GetMapping("/email")
    public ResponseEntity<Student> findByEmail(
            @RequestParam String email
    ) {
        Student student = studentService.findByEmail(email);
        if(student == null){
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.ok(student);
    }

    @GetMapping("/unExpected")
    public ResponseEntity<List<Student>> findAllUnExpected(
            @RequestParam String email, @RequestParam String name
    ) {
        List<Student> students = studentService.findAllUnException(email, name);
        return ResponseEntity.ok(students);
    }

    @GetMapping("/getSorted")
    public ResponseEntity<List<Student>> getSorted() {
        List<Student> students = studentService.findAll();
        return ResponseEntity.ok(students);
    }

}
