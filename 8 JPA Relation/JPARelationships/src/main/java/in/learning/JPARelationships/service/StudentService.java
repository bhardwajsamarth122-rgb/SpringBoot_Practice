package in.learning.JPARelationships.service;

import in.learning.JPARelationships.dto.Student;
import in.learning.JPARelationships.model.Department;
import in.learning.JPARelationships.repository.DepartmentRepository;
import in.learning.JPARelationships.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private  StudentRepository studentRepository;

    @Transactional
    public void save(Student student, Long id) {
        Department department = departmentRepository.findById(id);
        student.setDepartment(department);
        department.getStudents().add(student);
        studentRepository.save(student);
    }

    @Transactional
    public void save(Student student, String depart) {
        Department department = new Department();
        department.setName(depart);
        student.setDepartment(department);
        department.getStudents().add(student);
        departmentRepository.create(department);
        studentRepository.save(student);
    }


}
