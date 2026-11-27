package infrastructure.persistence.mapper;

import domain.model.Game;
import infrastructure.persistence.jpa.entity.GameEntity;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class GameEntityMapper {
    public Game toDomain(GameEntity entity) {
        if (entity == null) return null;
        return new Game(
                entity.getId(),
                entity.getTitle(),
                entity.getPrice().doubleValue(),
                entity.getGenre(),
                entity.getDescription()
        );
    }

    public GameEntity toEntity(Game domain) {
        if (domain == null) return null;
        GameEntity entity = new GameEntity();
        entity.setId(domain.getId());
        entity.setTitle(domain.getTitle());
        entity.setPrice(BigDecimal.valueOf(domain.getPrice()));
        entity.setGenre(domain.getGenre());
        entity.setDescription(domain.getDescription());
        return entity;
    }
}