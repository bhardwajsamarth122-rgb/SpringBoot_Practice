package in.learning.JPARelationships.service;

import in.learning.JPARelationships.dto.Student;
import in.learning.JPARelationships.model.Department;
import in.learning.JPARelationships.repository.DepartmentRepository;
import in.learning.JPARelationships.repository.StudentRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
