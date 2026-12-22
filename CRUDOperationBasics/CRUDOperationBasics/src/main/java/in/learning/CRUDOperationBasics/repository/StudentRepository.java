package in.learning.CRUDOperationBasics.repository;

import in.learning.CRUDOperationBasics.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentRepository {

    public Student saveStudent(Student studentReq){
        System.out.println("HaconaMatata");
        Student s1  = new Student();

        // simulating a student

        s1.setId(3L);
        s1.setName("Samarth");
        s1.setAge(22);
        s1.setRollNo(2311044L);
        s1.setEmail("bhardwajsamarth122@gmail.com");
        s1.setSubject("Spring Boot");
        return s1;
    }
}
