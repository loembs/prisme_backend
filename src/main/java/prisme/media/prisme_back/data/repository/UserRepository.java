package prisme.media.prisme_back.data.repository;

import prisme.media.prisme_back.data.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Optional<User> findByOauthProviderAndOauthId(String provider, String oauthId);

    boolean existsByEmail(String email);
}
