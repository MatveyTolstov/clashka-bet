package com.example.demo.service;

import com.example.demo.mapper.PlayerMapper;
import com.example.demo.model.Player;
import com.example.demo.modeldto.PlayerDTO;
import com.example.demo.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlayerService {
    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;

    public List<PlayerDTO> getAllPlayers() {
        return playerRepository.findAll().stream()
                .map(playerMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<PlayerDTO> getPlayerById(Long id) {
        return playerRepository.findById(id)
                .map(playerMapper::toDTO);
    }

    public Optional<PlayerDTO> getPlayerByName(String name) {
        return playerRepository.findByName(name)
                .map(playerMapper::toDTO);
    }

    public List<PlayerDTO> getPlayersByRatingGreaterThan(int minRating) {
        return playerRepository.findByRatingGreaterThan(minRating).stream()
                .map(playerMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<PlayerDTO> getPlayersByRatingLessThan(int maxRating) {
        return playerRepository.findByRatingLessThan(maxRating).stream()
                .map(playerMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public PlayerDTO createPlayer(PlayerDTO playerDTO) {
        Player player = new Player();
        player.setName(playerDTO.getName());
        player.setRating(playerDTO.getRating());
        Player savedPlayer = playerRepository.save(player);
        return playerMapper.toDTO(savedPlayer);
    }

    @Transactional
    public PlayerDTO updatePlayer(Long id, PlayerDTO playerDTO) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Игрок не найден"));
        if (playerDTO.getName() != null) {
            player.setName(playerDTO.getName());
        }
        if (playerDTO.getRating() != null) {
            player.setRating(playerDTO.getRating());
        }
        Player savedPlayer = playerRepository.save(player);
        return playerMapper.toDTO(savedPlayer);
    }

    @Transactional
    public void deletePlayer(Long id) {
        if (!playerRepository.existsById(id)) {
            throw new RuntimeException("Игрок не найден");
        }
        playerRepository.deleteById(id);
    }
}

