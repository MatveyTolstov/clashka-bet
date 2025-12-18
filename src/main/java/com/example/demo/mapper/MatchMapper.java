package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.model.Match;
import com.example.demo.modeldto.MatchDTO;

@Component
public class MatchMapper {
    public MatchDTO toDTO(Match match) {
        if (match == null) {
            return null;
        }
        MatchDTO dto = new MatchDTO();
        dto.setId(match.getId());
        dto.setStatus(match.getStatus());
        dto.setStartTime(match.getStartTime());
        dto.setPlayer1Id(match.getPlayer1() != null ? match.getPlayer1().getId() : null);
        dto.setPlayer1Name(match.getPlayer1() != null ? match.getPlayer1().getName() : null);
        dto.setPlayer2Id(match.getPlayer2() != null ? match.getPlayer2().getId() : null);
        dto.setPlayer2Name(match.getPlayer2() != null ? match.getPlayer2().getName() : null);
        dto.setWinnerId(match.getWinner() != null ? match.getWinner().getId() : null);
        dto.setWinnerName(match.getWinner() != null ? match.getWinner().getName() : null);
        dto.setCategoryId(match.getCategory() != null ? match.getCategory().getId() : null);
        dto.setCategoryName(match.getCategory() != null ? match.getCategory().getCategoryName() : null);
        dto.setTournamentId(match.getTournament() != null ? match.getTournament().getId() : null);
        dto.setTournamentName(match.getTournament() != null ? match.getTournament().getName() : null);
        return dto;
    }
}


