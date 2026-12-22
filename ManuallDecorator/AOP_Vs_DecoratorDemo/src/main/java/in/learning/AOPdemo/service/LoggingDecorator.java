package in.learning.AOPdemo.service;

import in.learning.AOPdemo.dto.Student;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary
public class LoggingDecorator implements StudentService{

    StudentServiceImpl studentImpl;

    public LoggingDecorator(StudentServiceImpl studentImpl) {
        this.studentImpl = studentImpl;
    }

    @Override
    public void createStudent(Student student) {

        LoggingImpl.statTime(
                "createStudent", "createStudent");

        try{
            Thread.sleep(1500);
        } catch(Exception e){
            e.addSuppressed(new Throwable("Sleep"));
        }

        studentImpl.createStudent(student);

        LoggingImpl.endingTime(
                "createStudent", "createStudent");
    }
}
