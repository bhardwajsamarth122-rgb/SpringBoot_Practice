package in.learning.AOPdemo.Repository;

import in.learning.AOPdemo.dto.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    public void createStudent(Student student){
        System.out.println("Student Created Successfully");
    }

}
