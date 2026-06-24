package com.uep.wap.service;

import com.uep.wap.dto.LobbiesDataDTO;
import com.uep.wap.dto.LobbyDTO;
import com.uep.wap.model.Lobby;
import com.uep.wap.repository.LobbyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LobbyService {

    private final LobbyRepository lobbyRepository;

    public LobbyService(LobbyRepository lobbyRepository) {
        this.lobbyRepository = lobbyRepository;
    }

    public LobbiesDataDTO getAllLobbiesAsDTO() {
        // 1. Получаем список из БД
        List<Lobby> lobbies = lobbyRepository.findAll();

        // 2. Превращаем каждую модель в DTO
        List<LobbyDTO> lobbyDTOs = lobbies.stream().map(lobby -> {
            LobbyDTO dto = new LobbyDTO();
            dto.setId(lobby.getId());
            dto.setName(lobby.getName());
            // Если в Lobby есть другие поля, добавь их здесь:
            // dto.setMaxPlayers(lobby.getMaxPlayers());
            return dto;
        }).collect(Collectors.toList());

        // 3. Упаковываем в DataDTO
        LobbiesDataDTO data = new LobbiesDataDTO();
        data.setLobbies(lobbyDTOs);

        return data;
    }
}