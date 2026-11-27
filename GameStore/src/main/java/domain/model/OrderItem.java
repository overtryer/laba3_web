package domain.model;

public class OrderItem {
    private Long gameId;
    private String title;
    private double price;
    private int quantity;

    public OrderItem() {

    }

    public OrderItem(Long gameId, String title, double price, int quantity) {
        this.gameId = gameId;
        this.title = title;
        this.price = price;
        this.quantity = quantity;
    }

    public Long getGameId() {
        return gameId;
    }
    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
