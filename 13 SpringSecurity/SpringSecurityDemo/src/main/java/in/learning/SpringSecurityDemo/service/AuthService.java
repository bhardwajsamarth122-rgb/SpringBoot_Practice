package in.learning.SpringSecurityDemo.service;

import in.learning.SpringSecurityDemo.Entity.Role;
import in.learning.SpringSecurityDemo.Entity.User;
import in.learning.SpringSecurityDemo.dto.UserRegisterRequestDto;
import in.learning.SpringSecurityDemo.dto.UserRegisterResponseDto;
import in.learning.SpringSecurityDemo.repository.RoleRepository;
import in.learning.SpringSecurityDemo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class AuthService {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(RoleRepository roleRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public UserRegisterResponseDto register(UserRegisterRequestDto registerRequestDto) {
        User user = new User();
        user.setUsername(registerRequestDto.getUsername());

        String encodedPassword =
                passwordEncoder.encode(registerRequestDto.getPassword());

        user.setPassword(encodedPassword);
        user.setEnabled(true);

        Optional<Role> roleOptional = roleRepository.findByName("User");
        Role role = roleOptional.orElseGet(() -> {
            Role newRole = new Role();
            newRole.setName("User");
            return roleRepository.save(newRole);
        });


        user.getRoles().add(role);
        userRepository.save(user);

        UserRegisterResponseDto userRegisterResponseDto = new UserRegisterResponseDto();
        userRegisterResponseDto.setUsername(registerRequestDto.getUsername());
        userRegisterResponseDto.setMessage("User Saved Successfully");

        return userRegisterResponseDto;
    }


}
