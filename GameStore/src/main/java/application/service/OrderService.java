package application.service;

import domain.exception.LimitExceededException;
import domain.exception.NotFoundException;
import domain.model.Game;
import domain.model.Order;
import domain.model.OrderItem;
import application.repository.GameRepository;
import application.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private final GameRepository gameRepository;
    private final OrderRepository orderRepository;

    public OrderService(GameRepository gameRepository, OrderRepository orderRepository) {
        this.gameRepository = gameRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Заказ с ID " + id + " не найден"));
    }

    @Transactional
    public Order createOrder(Map<Long, Integer> gameIdToQuantity) {
        if (orderRepository.count() >= 50) {
            throw new LimitExceededException("Достигнут лимит хранилища: нельзя оформить больше 50 заказов");
        }

        List<OrderItem> items = new ArrayList<>();
        double totalPrice = 0.0;

        for (Map.Entry<Long, Integer> entry : gameIdToQuantity.entrySet()) {
            Long gameId = entry.getKey();
            int quantity = entry.getValue();

            Game game = gameRepository.findById(gameId)
                    .orElseThrow(() -> new NotFoundException("Игра с ID " + gameId + " не найдена"));

            OrderItem item = new OrderItem(game.getId(), game.getTitle(), game.getPrice(), quantity);
            items.add(item);

            totalPrice += (game.getPrice() * quantity);
        }

        Order order = new Order(null, LocalDateTime.now(), items, totalPrice);
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        getOrderById(id);
        orderRepository.deleteById(id);
    }
}