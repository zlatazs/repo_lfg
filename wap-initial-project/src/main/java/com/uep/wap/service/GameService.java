package com.uep.wap.service;

import com.uep.wap.dto.GameDTO;
import com.uep.wap.dto.GamesDataDTO;
import com.uep.wap.model.Game;
import com.uep.wap.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    // Метод для получения списка всех игр в формате DTO
    public GamesDataDTO getAllGamesAsDTO() {
        // 1. Получаем список всех игр из базы
        List<Game> games = gameRepository.findAll();

        // 2. Преобразуем каждую модель Game в GameDTO
        List<GameDTO> gameDTOs = games.stream().map(game -> {
            GameDTO dto = new GameDTO();
            dto.setId(game.getId());
            dto.setName(game.getName());
            // Если в Game есть другие поля, добавь их здесь:
            // dto.setGenre(game.getGenre());
            return dto;
        }).collect(Collectors.toList());

        // 3. Упаковываем список в GamesDataDTO
        GamesDataDTO data = new GamesDataDTO();
        data.setGames(gameDTOs);

        return data;
    }

    // Метод для создания новой игры (если понадобится)
    public GameDTO addGame(GameDTO gameDTO) {
        Game game = new Game();
        game.setName(gameDTO.getName());
        // game.setGenre(gameDTO.getGenre());

        Game savedGame = gameRepository.save(game);

        // Возвращаем сохраненную игру в виде DTO
        GameDTO savedDTO = new GameDTO();
        savedDTO.setId(savedGame.getId());
        savedDTO.setName(savedGame.getName());

        return savedDTO;
    }
}