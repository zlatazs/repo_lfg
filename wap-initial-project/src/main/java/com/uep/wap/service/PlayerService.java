package com.uep.wap.service;

import com.uep.wap.dto.PlayerDTO;
import com.uep.wap.dto.PlayersDataDTO;
import com.uep.wap.model.Player;
import com.uep.wap.repository.PlayerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public PlayersDataDTO getAllPlayersAsDTO() {
        List<Player> players = playerRepository.findAll();
        List<PlayerDTO> playerDTOs = players.stream().map(this::mapToDTO).collect(Collectors.toList());

        PlayersDataDTO data = new PlayersDataDTO();
        data.setPlayers(playerDTOs);
        return data;
    }

    public PlayerDTO getPlayerById(Long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found with id: " + id));
        return mapToDTO(player);
    }

    public PlayerDTO addPlayer(PlayerDTO playerDTO) {
        // Используем конструктор с 4 аргументами, включая роль
        Player player = new Player(
                playerDTO.getNickname(),
                playerDTO.getSkillLevel(),
                playerDTO.getMmr(),
                playerDTO.getRole() != null ? playerDTO.getRole() : "PLAYER"
        );
        player.setCreatedAt(java.time.LocalDateTime.now());

        return mapToDTO(playerRepository.save(player));
    }

    public PlayerDTO updatePlayer(Long id, PlayerDTO playerDTO) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found with id: " + id));

        player.setNickname(playerDTO.getNickname());
        player.setSkillLevel(playerDTO.getSkillLevel());
        player.setMmr(playerDTO.getMmr());
        player.setRole(playerDTO.getRole()); // Обновляем роль

        return mapToDTO(playerRepository.save(player));
    }

    public void deletePlayer(Long id) {
        playerRepository.deleteById(id);
    }

    private PlayerDTO mapToDTO(Player player) {
        PlayerDTO dto = new PlayerDTO();
        dto.setId(player.getId());
        dto.setNickname(player.getNickname());
        dto.setSkillLevel(player.getSkillLevel());
        dto.setMmr(player.getMmr());
        dto.setRole(player.getRole()); // Добавили маппинг роли
        dto.setCreatedAt(player.getCreatedAt() != null ? player.getCreatedAt().toString() : null);

        return dto;
    }
}