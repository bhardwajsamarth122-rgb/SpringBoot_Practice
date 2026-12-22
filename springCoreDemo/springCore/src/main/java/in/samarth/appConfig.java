package in.samarth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan()
public class appConfig {
    @Bean
    public student createStudent(){
        return new student("Samarth", 23);
    }
}
