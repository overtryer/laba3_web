package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"app", "rest", "domain", "infrastructure", "application"})
@EnableJpaRepositories(basePackages = "infrastructure.persistence.jpa")
@EntityScan(basePackages = "infrastructure.persistence.jpa.entity")
public class GamestoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(GamestoreApplication.class, args);
    }
}

// http://localhost:8080/
// admin admin123
// user user123