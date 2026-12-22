package in.learning.AOPAnnotation.aspect;

import in.learning.AOPAnnotation.annotation.TrackTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SimpleAspect {

    private final Logger log = LoggerFactory.getLogger(SimpleAspect.class);

    @Around("@annotation(trackTime)")
    public Object TimeCheck(ProceedingJoinPoint p,
                            TrackTime trackTime) throws Throwable {
        long start = System.currentTimeMillis();
        try{
            return  p.proceed();
        }finally{
            long end = System.currentTimeMillis();

            String name = trackTime.Operation();
            if(name.isBlank()){
                name = p.getSignature().getName();
            }
            long warn = trackTime.warnAfter();
            long duration  = end - start;

            if(warn <= duration){
                log.info("Slow Operation Alert for {}; Time Taken -> {}", name, duration);
            } else {
                log.info("Current time for {} is {}", name, duration);
            }
        }

    }

}
