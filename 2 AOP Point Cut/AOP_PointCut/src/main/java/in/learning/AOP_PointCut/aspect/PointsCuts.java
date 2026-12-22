package in.learning.AOP_PointCut.aspect;

import org.aspectj.lang.annotation.Pointcut;

public class PointsCuts {

    @Pointcut("within(in.learning.AOP_PointCut.controller..*)")
    public void controllerLayer() {
    }

    @Pointcut("within(in.learning.AOP_PointCut.service..*)")
    public void serviceLayer() {
    }

    @Pointcut("execution(public * in.learning.AOP_PointCut..*(..))")
    public void publicMethod() {
    }

    @Pointcut("serviceLayer() && publicMethod()")
    public void publicServiceMethod() {
    }

    @Pointcut("execution(* in.learning.AOP_PointCut..*.get*(..))")
    public void getterMethod() {
    }
}