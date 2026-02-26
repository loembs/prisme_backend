package prisme.media.prisme_back.services;

import prisme.media.prisme_back.data.models.User;

import java.util.Optional;

public interface UserService {

    public Optional<User> findByEmail(String email);

    public boolean existsByEmail(String email);

    public User registerUser(User user);

    public User save(User user);

    public void updateLastLogin(Long userId);

    public long countUsers();
}
