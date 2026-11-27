package rest;

import application.dto.CreateOrderRequest;
import application.dto.OrderDto;
import application.dto.OrderLineRequest;
import application.mapper.OrderMapper;
import domain.model.Order;
import application.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Orders", description = "API для оформления и просмотра заказов")
public class OrderController {

    private final OrderService orderService;
    private final OrderMapper orderMapper;

    public OrderController(OrderService orderService, OrderMapper orderMapper) {
        this.orderService = orderService;
        this.orderMapper = orderMapper;
    }

    @Operation(summary = "Получить список всех заказов")
    @GetMapping
    public List<OrderDto> getAllOrders() {
        return orderService.getAllOrders().stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Получить заказ по ID")
    @GetMapping("/{id}")
    public OrderDto getOrderById(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return orderMapper.toDto(order);
    }

    @Operation(summary = "Оформить новый заказ (лимит 50)")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderDto createOrder(@Valid @RequestBody CreateOrderRequest request) {
        Map<Long, Integer> gameIdToQuantity = request.getItems().stream()
                .collect(Collectors.toMap(
                        OrderLineRequest::getGameId,
                        OrderLineRequest::getQuantity,
                        Integer::sum
                ));

        Order order = orderService.createOrder(gameIdToQuantity);
        return orderMapper.toDto(order);
    }

    @Operation(summary = "Удалить заказ по ID")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }
}