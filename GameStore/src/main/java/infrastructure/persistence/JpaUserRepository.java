package infrastructure.persistence;

import application.repository.UserRepository;
import domain.model.User;
import infrastructure.persistence.jpa.UserJpaRepository;
import infrastructure.persistence.jpa.entity.UserEntity;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public class JpaUserRepository implements UserRepository {
    private final UserJpaRepository jpaRepository;

    public JpaUserRepository(UserJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jpaRepository.findByUsername(username).map(this::toDomain);
    }

    @Override
    public User save(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setUsername(user.getUsername());
        entity.setPassword(user.getPassword());
        entity.setRole(user.getRole());
        return toDomain(jpaRepository.save(entity));
    }

    private User toDomain(UserEntity entity) {
        return new User(entity.getId(), entity.getUsername(), entity.getPassword(), entity.getRole());
    }
}