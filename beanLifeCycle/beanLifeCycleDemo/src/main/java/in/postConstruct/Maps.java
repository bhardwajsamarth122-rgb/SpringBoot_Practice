package in.postConstruct;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class Maps {

    private Map<Integer, String> map;

    public Maps(Map<Integer, String> map) {
        this.map = map;
    }

    @PostConstruct
    public void putName(){
        map.put(1, "Krishna");
        map.put(2, "Samarth");
        System.out.println("Post-Construct Method is been called");
    }

    @PreDestroy
    public void clearAll(){
        map.clear();
    }

    public String getName(int key){

        System.out.println("map got cleared in pre-distroy method");
        return map.get(key);
    }
}
