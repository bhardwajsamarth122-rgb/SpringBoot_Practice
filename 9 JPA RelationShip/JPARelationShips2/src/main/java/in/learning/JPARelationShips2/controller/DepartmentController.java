package in.learning.JPARelationShips2.controller;

import in.learning.JPARelationShips2.model.Department;
import in.learning.JPARelationShips2.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    @Autowired
    private DepartmentService DepartmentService;

    @PostMapping
    public ResponseEntity<String> createDepartment(@RequestBody Department department) {
        DepartmentService.createDepartment(department);
        return ResponseEntity.ok("Done");
    }

    @PostMapping("/student")
    public ResponseEntity<String> createDepartment(
            @RequestBody Department department,
            @RequestParam String student
    ) {
        DepartmentService.createDepartment(department, student);
        return ResponseEntity.ok("Done");
    }
}
