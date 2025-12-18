package com.example.demo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Tournament;
import com.example.demo.model.TournamentStatus;

@Repository
public interface TournamentRepository extends JpaRepository<Tournament, Long> {
    List<Tournament> findByStatus(TournamentStatus status);
    List<Tournament> findByCategory_Id(Long categoryId);
    List<Tournament> findByStartDateBetween(LocalDateTime start, LocalDateTime end);
    List<Tournament> findByWinner_Id(Long winnerId);
}

