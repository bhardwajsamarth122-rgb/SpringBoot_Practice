package in.learning.AOP_PointCut.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

//@Component
//@Aspect
public class LoggingAspect {

    private final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Before(value = "execution(String in.learning.AOP_PointCut.service.StudentService.getStudent())")
    public void logBeforeMethod() {
        log.info("**** Method Intercepted ****");
    }

    @Before("execution(* in.learning.AOP_PointCut.service.StudentService.createStudent(..))")
    public void logBeforeMethod2() {
        log.info("**** Method Intercepted Before Creation Of Student ****");
    }

    @Before(value = "execution(* in.learning.AOP_PointCut.service..*(..))")
    public void logBeforeMethod3() {
        log.info("**** Method Intercepted For All ****");
    }

    @Before("within(in.learning.AOP_PointCut.service.StudentService)")
    public void beforeWithin(){
        log.info("**** Logging Intercepted using within designator ****");
    }

    @Before("@annotation(jdk.jfr.Timestamp)")
    public void beforeWithAnnotation(){
        log.info("**** Logging Intercepted using @annotation(jdk.jfr.Timestamp) ****");
    }


    @Before("bean(studentService)")
    public void beforeWithBean() {
        log.info("**** Logging Intercepted using bean ****");
    }


    }
