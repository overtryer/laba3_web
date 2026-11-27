package domain.model;

public class Game {
    private Long id;
    private String title;
    private double price;
    private String genre;
    private String description;

    public Game() {

    }

    public Game(Long id, String title, double price, String genre, String description) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.genre = genre;
        this.description = description;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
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
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
