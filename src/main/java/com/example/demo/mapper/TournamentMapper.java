package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.model.Tournament;
import com.example.demo.modeldto.TournamentDTO;

@Component
public class TournamentMapper {
    public TournamentDTO toDTO(Tournament tournament) {
        if (tournament == null) {
            return null;
        }
        TournamentDTO dto = new TournamentDTO();
        dto.setId(tournament.getId());
        dto.setName(tournament.getName());
        dto.setDescription(tournament.getDescription());
        dto.setStartDate(tournament.getStartDate());
        dto.setEndDate(tournament.getEndDate());
        dto.setPrizePool(tournament.getPrizePool());
        dto.setStatus(tournament.getStatus());
        dto.setCategoryId(tournament.getCategory() != null ? tournament.getCategory().getId() : null);
        dto.setCategoryName(tournament.getCategory() != null ? tournament.getCategory().getCategoryName() : null);
        dto.setWinnerId(tournament.getWinner() != null ? tournament.getWinner().getId() : null);
        dto.setWinnerName(tournament.getWinner() != null ? tournament.getWinner().getName() : null);
        return dto;
    }
}


