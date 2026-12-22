package in.learning.JPARelationShips2.service;

import in.learning.JPARelationShips2.dto.Student;
import in.learning.JPARelationShips2.model.Department;
import in.learning.JPARelationShips2.repository.DepartmentRepository;
import in.learning.JPARelationShips2.repository.StudentRepository;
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
