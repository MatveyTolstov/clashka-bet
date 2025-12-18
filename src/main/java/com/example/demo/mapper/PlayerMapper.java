package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.model.Player;
import com.example.demo.modeldto.PlayerDTO;

@Component
public class PlayerMapper {
    public PlayerDTO toDTO(Player player) {
        if (player == null) {
            return null;
        }
        return new PlayerDTO(player.getId(), player.getName(), player.getRating());
    }

    public Player toEntity(PlayerDTO playerDTO) {
        if (playerDTO == null) {
            return null;
        }
        Player player = new Player();
        player.setId(playerDTO.getId());
        player.setName(playerDTO.getName());
        player.setRating(playerDTO.getRating());
        return player;
    }
}


