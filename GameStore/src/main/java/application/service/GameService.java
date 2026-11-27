package application.service;

import domain.exception.LimitExceededException;
import domain.exception.NotFoundException;
import domain.model.Game;
import application.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

@Service
public class GameService {
    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Game getGameById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Игра с ID " + id + " не найдена"));
    }

    public Game createGame(Game game) {
        if (gameRepository.count() >= 50) {
            throw new LimitExceededException("Достигнут лимит хранилища: нельзя добавить больше 50 игр");
        }
        return gameRepository.save(game);
    }

    @Transactional
    public Game updateGame(Long id, Game updatedGame) {
        Game existing = getGameById(id);
        existing.setTitle(updatedGame.getTitle());
        existing.setPrice(updatedGame.getPrice());
        existing.setGenre(updatedGame.getGenre());
        existing.setDescription(updatedGame.getDescription());
        return gameRepository.save(existing);
    }

    public void deleteGame(Long id) {
        getGameById(id);
        gameRepository.deleteById(id);
    }
}