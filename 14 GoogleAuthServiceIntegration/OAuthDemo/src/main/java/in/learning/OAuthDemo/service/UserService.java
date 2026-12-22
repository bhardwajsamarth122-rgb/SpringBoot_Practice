package in.learning.OAuthDemo.service;

import in.learning.OAuthDemo.entity.User;
import in.learning.OAuthDemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User RegisterOrUpdate(
            String provider,
            OidcUser oidcUser
    ) {

        String providerSubject = oidcUser.getSubject();

        Optional<User> existingUser = userRepository.findByProviderAndProviderSubject(
                provider, providerSubject
        );

        if( existingUser.isPresent() ) {
            User user = existingUser.get();
            user.setName(oidcUser.getClaimAsString("name"));
            user.setEmail(oidcUser.getClaimAsString("email"));

            return user;

        }

        User user = new User(oidcUser.getName(), oidcUser.getEmail(), provider, providerSubject);

        userRepository.save(user);
        return user;

    }

    public Optional<User> findByProviderAndSubject(
            String provider,
            String subject
    ) {
        return userRepository.findByProviderAndProviderSubject(provider, subject);
    }
}
