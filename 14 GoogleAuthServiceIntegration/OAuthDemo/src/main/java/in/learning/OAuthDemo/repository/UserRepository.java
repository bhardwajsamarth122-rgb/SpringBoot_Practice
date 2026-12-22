package in.learning.OAuthDemo.repository;

import in.learning.OAuthDemo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByProviderAndProviderSubject(
            String provider,
            String providerSubject
    );

}
