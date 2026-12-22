package in.learning.JPARelationShips2.service;

import in.learning.JPARelationShips2.dto.Student;
import in.learning.JPARelationShips2.model.Department;
import in.learning.JPARelationShips2.repository.DepartmentRepository;
import in.learning.JPARelationShips2.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Transactional
    public void createDepartment(Department department){
        departmentRepository.create(department);
    }

    @Transactional
    public void createDepartment(Department department, String student1){
        Student student  = new Student();
        student.setName(student1);
        department.addStudent(student);
        student.setDepartment(department);
        departmentRepository.create(department);
        studentRepository.save(student);
    }

}
