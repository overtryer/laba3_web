package application.dto;

import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {
    private Long id;
    private LocalDateTime createdAt;
    private List<OrderLineDto> items;
    private double totalPrice;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public List<OrderLineDto> getItems() {
        return items;
    }
    public void setItems(List<OrderLineDto> items) {
        this.items = items;
    }
    public double getTotalPrice() {
        return totalPrice;
    }
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public static class OrderLineDto {
        private String title;
        private double price;
        private int quantity;

        public OrderLineDto(String title, double price, int quantity) {
            this.title = title;
            this.price = price;
            this.quantity = quantity;
        }
        public String getTitle() {
            return title;
        }
        public double getPrice() {
            return price;
        }
        public int getQuantity() {
            return quantity;
        }
    }
}