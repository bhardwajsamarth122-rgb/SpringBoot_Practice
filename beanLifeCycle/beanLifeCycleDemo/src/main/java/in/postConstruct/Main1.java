package in.postConstruct;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main1 {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(appConfig.class);

        Maps map = context.getBean(Maps.class);
        //System.out.println(map.getName(1));

        context.close();
    }

}
