package rest;

import application.dto.CreateGameRequest;
import application.dto.GameDto;
import application.dto.UpdateGameRequest;
import application.mapper.GameMapper;
import domain.model.Game;
import application.service.GameService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/games")
@Tag(name = "Games", description = "API для управления играми (товарами)")
public class GameController {

    private final GameService gameService;
    private final GameMapper gameMapper;

    public GameController(GameService gameService, GameMapper gameMapper) {
        this.gameService = gameService;
        this.gameMapper = gameMapper;
    }

    @Operation(summary = "Получить список всех игр")
    @GetMapping
    public List<GameDto> getAllGames() {
        return gameService.getAllGames().stream()
                .map(gameMapper::toDto)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Получить игру по ID")
    @GetMapping("/{id}")
    public GameDto getGameById(@PathVariable Long id) {
        Game game = gameService.getGameById(id);
        return gameMapper.toDto(game);
    }

    @Operation(summary = "Добавить новую игру (лимит 50)")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameDto createGame(@Valid @RequestBody CreateGameRequest request) {
        Game game = gameMapper.toDomain(request);
        Game savedGame = gameService.createGame(game);
        return gameMapper.toDto(savedGame);
    }

    @Operation(summary = "Обновить существующую игру")
    @PutMapping("/{id}")
    public GameDto updateGame(@PathVariable Long id, @Valid @RequestBody UpdateGameRequest request) {
        Game game = gameMapper.toDomain(request);
        Game updatedGame = gameService.updateGame(id, game);
        return gameMapper.toDto(updatedGame);
    }

    @Operation(summary = "Удалить игру по ID")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);
    }
}