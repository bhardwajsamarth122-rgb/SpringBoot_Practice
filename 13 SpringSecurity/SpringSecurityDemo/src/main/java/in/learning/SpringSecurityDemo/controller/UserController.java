package in.learning.SpringSecurityDemo.controller;

import in.learning.SpringSecurityDemo.dto.UserRegisterRequestDto;
import in.learning.SpringSecurityDemo.dto.UserRegisterResponseDto;
import in.learning.SpringSecurityDemo.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class UserController {

    @Autowired
    private AuthService authService;


    @GetMapping("/hello")
    public ResponseEntity<String> create(Authentication auth) {
        return ResponseEntity.ok("Hello, " + auth.getName() + " you are logged in ! ");
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(
            @RequestBody UserRegisterRequestDto registerRequestDto
            ) {
            UserRegisterResponseDto userRegisterResponseDto =  authService.register(registerRequestDto);
            return  ResponseEntity.status(201).body(userRegisterResponseDto);
    }

}
