package in.initAnDistrotMathod;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main2 {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(appConfig.class);

        dummy1 bean = context.getBean(dummy1.class);
        context.close();
    }
}
