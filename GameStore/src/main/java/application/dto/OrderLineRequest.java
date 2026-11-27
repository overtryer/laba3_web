package application.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class OrderLineRequest {
    @NotNull(message = "ID игры обязательно")
    private Long gameId;

    @Positive(message = "Количество должно быть больше нуля")
    private int quantity;

    public Long getGameId() {
        return gameId;
    }
    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
