package com.example.demo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Match;
import com.example.demo.model.MatchStatus;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
    List<Match> findByTournament_Id(Long tournamentId);
    List<Match> findByCategory_Id(Long categoryId);
    List<Match> findByPlayer1_IdOrPlayer2_Id(Long player1Id, Long player2Id);
    List<Match> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);
    List<Match> findByWinner_Id(Long winnerId);
    List<Match> findByStatus(MatchStatus status);
}

