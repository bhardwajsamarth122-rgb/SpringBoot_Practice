package in.learning.AOP_PointCut.controller;

import in.learning.AOP_PointCut.dto.Student;
import in.learning.AOP_PointCut.service.DummyService;
import in.learning.AOP_PointCut.service.DummyServiceTarget;
import in.learning.AOP_PointCut.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final DummyService dummyservice;
    private final DummyServiceTarget dummyservicetarget;

    private final StudentService studentService;

    public StudentController(DummyService dummyservice, DummyServiceTarget dummyservicetarget, StudentService studentService) {
        this.dummyservice = dummyservice;
        this.dummyservicetarget = dummyservicetarget;
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody
                                                     Student student) {
        Student st = studentService.createStudent(student);
        return ResponseEntity.status(201).body(st);
    }

    @GetMapping
    public ResponseEntity<String> getStudent() {
        return ResponseEntity.status(201).body(studentService.getStudent());
    }

    @GetMapping("/dummy")
    public void getDummy(){
        dummyservice.dummy();
        dummyservicetarget.dummy();
    }


}
