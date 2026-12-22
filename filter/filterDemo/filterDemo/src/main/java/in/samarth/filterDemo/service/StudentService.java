package in.samarth.filterDemo.service;

import in.samarth.filterDemo.dto.Student;
import in.samarth.filterDemo.dto.StudentResponseDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public StudentResponseDto createStudent(Student student){
        StudentResponseDto studentResponse = new StudentResponseDto();

        studentResponse.setName(student.getName());
        studentResponse.setMessage("Student Created");

        return studentResponse;
//        try{
//            Thread.sleep(2000);
//        }catch(Exception ignored){};
    }



}
