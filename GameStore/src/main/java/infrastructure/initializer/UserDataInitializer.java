package infrastructure.initializer;

import application.repository.UserRepository;
import domain.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserDataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("admin").isEmpty()) {
            userRepository.save(new User(null, "admin", passwordEncoder.encode("admin123"), "ADMIN"));
        }
        if (userRepository.findByUsername("user").isEmpty()) {
            userRepository.save(new User(null, "user", passwordEncoder.encode("user123"), "USER"));
        }
    }
}