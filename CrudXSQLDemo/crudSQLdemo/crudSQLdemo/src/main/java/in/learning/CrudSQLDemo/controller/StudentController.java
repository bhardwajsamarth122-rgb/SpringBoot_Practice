package in.learning.CrudSQLDemo.controller;

import in.learning.CrudSQLDemo.dto.CreateStudentRequestDTO;
import in.learning.CrudSQLDemo.dto.StudentResponseDTO;
import in.learning.CrudSQLDemo.dto.UpdateStudentRequestDTO;
import in.learning.CrudSQLDemo.dto.UpdateStudentResponseDTO;
import in.learning.CrudSQLDemo.entity.Student;
import in.learning.CrudSQLDemo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    // Constructor !

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // <------------------------------- POST Function ------------------------------->

    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid
                                                            @RequestBody
                                                            CreateStudentRequestDTO createStudentRequestDTO) {
        StudentResponseDTO addedStudent = studentService.addStudent(createStudentRequestDTO);

        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(addedStudent);
    }

    // <------------------------------- GET Function ------------------------------->

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudent(@PathVariable Long id){
        StudentResponseDTO studentResp = studentService.getStudent(id);

//        if(studentResp == null){
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
//        }

        return ResponseEntity.status(200).body(studentResp);
    }

    // <------------------------------- GET ALL Function ------------------------------->

    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAll(){
        List<StudentResponseDTO> studentList = studentService.getAll();

        if (studentList.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }

        return ResponseEntity.status(200).body(studentList);
    }

    // <------------------------------- PUT (Update) Function ------------------------------->

    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponseDTO> updateStudent(@PathVariable Long id,
                                                                  @Valid
                                                                  @RequestBody
                                                                  UpdateStudentRequestDTO updateStudentRequestDTO){
        UpdateStudentResponseDTO studentResp = studentService.updateStudent(id, updateStudentRequestDTO);
        if(studentResp == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        return ResponseEntity.status(200).body(studentResp);
    }

    // <-------------------------------  DELETE Function ------------------------------->

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(204).body("Deletion Successfully Executed");
    }

    // Soft Delete
    @PatchMapping("/softDelete/{id}")
    public ResponseEntity<String> softDeleteStudent(@PathVariable Long id){
        studentService.softDelete(id);

        return ResponseEntity.status(201).body(null);
    }

}
