package in.lerning.AOPStart.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggerAspect {
    private static final Logger log = LoggerFactory.getLogger(LoggerAspect.class);

    // When                                         //Where
    @Before("execution(String in.lerning.AOPStart.service.StudentService.createStudent())")  // pointCut expression
    public void logging(){
        // What ?
        log.info("Logging Started");
    }
    @AfterReturning("execution(String in.lerning.AOPStart.service.StudentService.createStudent())")  // pointCut expression
    public void AfterReturning(){
        log.info("Logging Ended");
    }

    @AfterThrowing(
            value = "execution(* in.lerning.AOPStart.service.StudentService.createStudent())",
            throwing = "e"

    ) // pointCut expression
    public void AfterThrowing(Throwable e){
       log.info("Logging Ended with Exception :" + e.getClass().getName());
    }

    @After("execution(* in.lerning.AOPStart.service.StudentService.createStudent())") // pointCut expression
    public void after(){
        log.info("every thing ended and i am called anyway !");
    }


    @Around(value = "execution(* in.lerning.AOPStart.service.StudentService.createStudent())" )
    public Object around(ProceedingJoinPoint jp) throws Throwable {
        log.info("Logging Around Started");

        boolean flag = false;

        try{
            // i can call it multiple times if i want to do so !!
            Object ans1 = jp.proceed();
            System.out.println("First result: " + ans1);

            Object ans2 = jp.proceed();
            System.out.println("Second result: " + ans2);

            return ans2;
        } catch(Exception e){
            System.out.println("Execution Failed : " + e.getMessage());
            flag = true;
            return e.getClass().getName();
        }finally{
            if(flag){
                System.out.println("Execution completed With error");
            }else{
                System.out.println("Execution completed Successfully");
            }

        }
    }

}