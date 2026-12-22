package in.lerning.AOPStart.service;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public String createStudent(){
        System.out.println("Creating student");
//        var allowed = false;
//        if(!allowed){
//            throw new RuntimeException();
//       }
        return "Student Created Successfully";
    }
}
