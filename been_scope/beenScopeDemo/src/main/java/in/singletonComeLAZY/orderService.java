package in.singletonComeLAZY;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class orderService {
    public orderService(){
        System.out.println("Lazy Bean has been created");
    }
}
