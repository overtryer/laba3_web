package infrastructure.persistence.mapper;

import domain.model.Order;
import domain.model.OrderItem;
import infrastructure.persistence.jpa.entity.OrderEntity;
import infrastructure.persistence.jpa.entity.OrderItemEntity;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.stream.Collectors;

@Component
public class OrderEntityMapper {
    public Order toDomain(OrderEntity entity) {
        if (entity == null) return null;
        return new Order(
                entity.getId(),
                entity.getCreatedAt(),
                entity.getItems().stream()
                        .map(i -> new OrderItem(i.getGameId(), i.getTitle(), i.getPrice().doubleValue(), i.getQuantity()))
                        .collect(Collectors.toList()),
                entity.getTotalPrice().doubleValue()
        );
    }

    public OrderEntity toEntity(Order domain) {
        if (domain == null) return null;
        OrderEntity entity = new OrderEntity();
        entity.setId(domain.getId());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setTotalPrice(BigDecimal.valueOf(domain.getTotalPrice()));

        for (OrderItem item : domain.getItems()) {
            OrderItemEntity itemEntity = new OrderItemEntity();
            itemEntity.setGameId(item.getGameId());
            itemEntity.setTitle(item.getTitle());
            itemEntity.setPrice(BigDecimal.valueOf(item.getPrice()));
            itemEntity.setQuantity(item.getQuantity());
            entity.addItem(itemEntity);
        }
        return entity;
    }
}