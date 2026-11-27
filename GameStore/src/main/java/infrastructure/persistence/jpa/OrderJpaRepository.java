package infrastructure.persistence.jpa;

import infrastructure.persistence.jpa.entity.OrderEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface OrderJpaRepository extends JpaRepository<OrderEntity, Long> {

    @EntityGraph(attributePaths = {"items"})
    List<OrderEntity> findAll();

    @EntityGraph(attributePaths = {"items"})
    Optional<OrderEntity> findById(Long id);
}