package in.learning.AOP_PointCut.service;

import in.learning.AOP_PointCut.dto.Student;
import jdk.jfr.Timestamp;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Timestamp
    public Student createStudent(Student student){
        System.out.println("Student Saved");
        return student;
    }

    public String getStudent(){
        String s = "All Student Data";
        System.out.println(s);
        return s;
    }
}
