package in.learning.ProfileDemoApplication.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/demo")
public class DemoController {
    @Value("${samarth.bhardwaj.message}")
    private String message;

    @Value("${samarth.bhardwaj.code}")
    private Integer code;

    @Value("${samarth.bhardwaj.list}")
    private List<String> names;

    @GetMapping("/greet")
    public ResponseEntity<String> greet(){
        System.out.println(names);
        return ResponseEntity.status(200).body(message + " : " + code);
    }
}
