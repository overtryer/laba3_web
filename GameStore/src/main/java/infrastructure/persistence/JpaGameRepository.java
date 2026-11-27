package infrastructure.persistence;

import application.repository.GameRepository;
import domain.model.Game;
import infrastructure.persistence.jpa.GameJpaRepository;
import infrastructure.persistence.jpa.entity.GameEntity;
import infrastructure.persistence.mapper.GameEntityMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaGameRepository implements GameRepository {
    private final GameJpaRepository jpaRepository;
    private final GameEntityMapper mapper;

    public JpaGameRepository(GameJpaRepository jpaRepository, GameEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Game> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public Optional<Game> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Game save(Game game) {
        GameEntity entity = mapper.toEntity(game);
        GameEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }
}