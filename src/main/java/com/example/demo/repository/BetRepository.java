package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Bet;
import com.example.demo.model.BetStatus;
import com.example.demo.model.BetType;

@Repository
public interface BetRepository extends JpaRepository<Bet, Long> {
    List<Bet> findByUser_IdUser(Long userId);
    List<Bet> findByMatch_Id(Long matchId);
    List<Bet> findByTournament_Id(Long tournamentId);
    List<Bet> findByBetType(BetType betType);
    List<Bet> findByBetStatus(BetStatus betStatus);
    List<Bet> findByUser_IdUserAndBetStatus(Long userId, BetStatus betStatus);
    List<Bet> findByTournament_IdAndBetType(Long tournamentId, BetType betType);
    List<Bet> findByTournament_IdAndSelectedPlayer_Id(Long tournamentId, Long playerId);
}

