package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.model.Bet;
import com.example.demo.modeldto.BetDTO;

@Component
public class BetMapper {
    public BetDTO toDTO(Bet bet) {
        if (bet == null) {
            return null;
        }
        BetDTO dto = new BetDTO();
        dto.setId(bet.getId());
        dto.setUserId(bet.getUser() != null ? bet.getUser().getIdUser() : null);
        dto.setUserLogin(bet.getUser() != null ? bet.getUser().getLogin() : null);
        dto.setMatchId(bet.getMatch() != null ? bet.getMatch().getId() : null);
        dto.setTournamentId(bet.getTournament() != null ? bet.getTournament().getId() : null);
        dto.setTournamentName(bet.getTournament() != null ? bet.getTournament().getName() : null);
        dto.setSelectedPlayerId(bet.getSelectedPlayer() != null ? bet.getSelectedPlayer().getId() : null);
        dto.setSelectedPlayerName(bet.getSelectedPlayer() != null ? bet.getSelectedPlayer().getName() : null);
        dto.setBetType(bet.getBetType());
        dto.setAmount(bet.getAmount());
        dto.setOdds(bet.getOdds());
        dto.setPotentialWin(bet.getPotentialWin());
        dto.setPlacedAt(bet.getPlacedAt());
        dto.setBetStatus(bet.getBetStatus());
        return dto;
    }
}


