package in.initAnDistrotMathod;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class appConfig {

    @Bean(initMethod = "start", destroyMethod = "stop")
    public dummy1 getDummy(){
        return new dummy1();
    }
}
