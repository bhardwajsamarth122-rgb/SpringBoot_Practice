package in.learning.SpringSecurityDemo.service;

import in.learning.SpringSecurityDemo.Entity.CustomUserDetails;
import in.learning.SpringSecurityDemo.Entity.User;
import in.learning.SpringSecurityDemo.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private UserRepository userRepository;

    public CustomUserDetailsService (UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username).
                orElseThrow(() -> new UsernameNotFoundException(
                        "User Not Found Exception"
                ));
        return new CustomUserDetails(user);
    }
}
