package in.learning.Intercepter.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/api/student")
    public ResponseEntity<String> CreateStudent(){
        System.out.println("i am inside u");
        return ResponseEntity.
                status(HttpStatus.CREATED)
                .body("Student Created Successfully");
    }
}
