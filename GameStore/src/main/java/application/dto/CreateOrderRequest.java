package application.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class CreateOrderRequest {
    @NotEmpty(message = "Заказ не может быть пустым")
    @Valid
    private List<OrderLineRequest> items;

    public List<OrderLineRequest> getItems() {
        return items;
    }
    public void setItems(List<OrderLineRequest> items) {
        this.items = items;
    }
}