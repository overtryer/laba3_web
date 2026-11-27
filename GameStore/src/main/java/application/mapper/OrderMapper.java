package application.mapper;

import application.dto.OrderDto;
import domain.model.Order;
import domain.model.OrderItem;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class OrderMapper {
    public OrderDto toDto(Order order) {
        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setTotalPrice(order.getTotalPrice());
        dto.setItems(order.getItems().stream()
                .map(item -> new OrderDto.OrderLineDto(item.getTitle(), item.getPrice(), item.getQuantity()))
                .collect(Collectors.toList()));
        return dto;
    }
}