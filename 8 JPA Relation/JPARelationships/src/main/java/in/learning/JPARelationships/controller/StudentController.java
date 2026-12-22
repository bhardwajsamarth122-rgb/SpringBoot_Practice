package in.learning.JPARelationships.controller;

import in.learning.JPARelationships.dto.Student;
import in.learning.JPARelationships.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private  StudentService studentService;

    @PostMapping("/{dept_id}")
    public ResponseEntity<String> createStudent(
            @RequestBody Student student,
            @PathVariable Long dept_id
            ) {
        studentService.save(student, dept_id);
        return ResponseEntity.ok("Done");
    }

    @PostMapping
    public ResponseEntity<String> createStudent(
            @RequestBody Student student,
            @RequestParam String depart
    ) {
        studentService.save(student, depart);
        return ResponseEntity.ok("Done");
    }


}
