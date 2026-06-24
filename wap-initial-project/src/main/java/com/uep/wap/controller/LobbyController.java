package com.uep.wap.controller;

import com.uep.wap.dto.LobbyDTO;
import com.uep.wap.dto.LobbiesDataDTO;
import com.uep.wap.service.LobbyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lobbies")
public class LobbyController {

    private final LobbyService lobbyService;

    public LobbyController(LobbyService lobbyService) {
        this.lobbyService = lobbyService;
    }

    @GetMapping
    public ResponseEntity<LobbiesDataDTO> getAllLobbies() {
        // Мы будем вызывать метод, который возвращает DTO
        LobbiesDataDTO response = lobbyService.getAllLobbiesAsDTO();
        return ResponseEntity.ok(response);
    }
}