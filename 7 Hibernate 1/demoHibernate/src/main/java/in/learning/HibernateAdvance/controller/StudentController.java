package in.learning.HibernateAdvance.controller;

import in.learning.HibernateAdvance.dto.Student;
import in.learning.HibernateAdvance.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public void save(@RequestBody Student student) {
        studentService.save(student);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable long id) {
        Student student = studentService.fingById(id);

        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        return ResponseEntity.status(200).body(student);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable long id) {
        studentService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public void update(@RequestBody Student student, @PathVariable long id) {
        studentService.update(student, id);
    }
}
