package infrastructure.persistence.jpa;

import infrastructure.persistence.jpa.entity.GameEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameJpaRepository extends JpaRepository<GameEntity, Long> {
}