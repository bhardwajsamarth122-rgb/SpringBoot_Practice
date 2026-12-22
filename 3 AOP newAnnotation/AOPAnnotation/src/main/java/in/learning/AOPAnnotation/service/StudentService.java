package in.learning.AOPAnnotation.service;

import in.learning.AOPAnnotation.annotation.TrackTime;
import in.learning.AOPAnnotation.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @TrackTime(
            warnAfter = 2000,
            Operation = "Saving Student"
    )
    public String saveStudent(Student student) {
        try{
            Thread.sleep(1375);
        }catch(Exception e){
            // Khaali chodh do !
        }
        String s = "Student Saved";
        System.out.println(student.getName() + " is created");
        return s;
    }

    public void getStudent(){
        String s = "Samarth is the existing as a Student";
        System.out.println(s);
    }
}
