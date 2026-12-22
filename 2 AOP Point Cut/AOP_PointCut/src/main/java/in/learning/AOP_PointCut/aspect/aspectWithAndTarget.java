package in.learning.AOP_PointCut.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class aspectWithAndTarget {

    private final Logger log = LoggerFactory.getLogger(aspectWithAndTarget.class);

    @Before("@within(org.springframework.stereotype.Service)")
    public void beforeServiceWithin(){
        log.info("@within is been called");
    }

    @Before("@target(org.springframework.stereotype.Service) && " +
            "within(in.learning.AOP_PointCut.service..*)")
    public void beforeServiceTarget(){
        log.info("@target is been called");
    }

}
