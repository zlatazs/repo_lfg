package com.uep.wap.controller;

import com.uep.wap.dto.GameDTO;
import com.uep.wap.dto.GamesDataDTO;
import com.uep.wap.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public ResponseEntity<GamesDataDTO> getAllGames() {
        return ResponseEntity.ok(gameService.getAllGamesAsDTO());
    }
}