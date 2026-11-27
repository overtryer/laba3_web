package application.mapper;

import application.dto.CreateGameRequest;
import application.dto.GameDto;
import domain.model.Game;
import org.springframework.stereotype.Component;

@Component
public class GameMapper {
    public Game toDomain(CreateGameRequest request) {
        return new Game(null, request.getTitle(), request.getPrice(), request.getGenre(), request.getDescription());
    }

    public Game toDomain(application.dto.UpdateGameRequest request) {
        return new Game(null, request.getTitle(), request.getPrice(), request.getGenre(), request.getDescription());
    }

    public GameDto toDto(Game game) {
        GameDto dto = new GameDto();
        dto.setId(game.getId());
        dto.setTitle(game.getTitle());
        dto.setPrice(game.getPrice());
        dto.setGenre(game.getGenre());
        dto.setDescription(game.getDescription());
        return dto;
    }
}