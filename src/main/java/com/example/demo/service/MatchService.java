package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.mapper.MatchMapper;
import com.example.demo.model.CategoryMatch;
import com.example.demo.model.Match;
import com.example.demo.model.MatchStatus;
import com.example.demo.model.Player;
import com.example.demo.model.Tournament;
import com.example.demo.modeldto.MatchDTO;
import com.example.demo.repository.CategoryMatchRepository;
import com.example.demo.repository.MatchRepository;
import com.example.demo.repository.PlayerRepository;
import com.example.demo.repository.TournamentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MatchService {
    private final MatchRepository matchRepository;
    private final PlayerRepository playerRepository;
    private final CategoryMatchRepository categoryMatchRepository;
    private final TournamentRepository tournamentRepository;
    private final MatchMapper matchMapper;

    public List<MatchDTO> getAllMatches() {
        return matchRepository.findAll().stream()
                .map(matchMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<MatchDTO> getMatchById(Long id) {
        return matchRepository.findById(id)
                .map(matchMapper::toDTO);
    }

    public List<MatchDTO> getMatchesByTournament(Long tournamentId) {
        return matchRepository.findByTournament_Id(tournamentId).stream()
                .map(matchMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<MatchDTO> getMatchesByCategory(Long categoryId) {
        return matchRepository.findByCategory_Id(categoryId).stream()
                .map(matchMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<MatchDTO> getMatchesByPlayer(Long playerId) {
        return matchRepository.findByPlayer1_IdOrPlayer2_Id(playerId, playerId).stream()
                .map(matchMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<MatchDTO> getMatchesByDateRange(LocalDateTime start, LocalDateTime end) {
        return matchRepository.findByStartTimeBetween(start, end).stream()
                .map(matchMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<MatchDTO> getMatchesByStatus(MatchStatus status) {
        return matchRepository.findByStatus(status).stream()
                .map(matchMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public MatchDTO createMatch(MatchDTO matchDTO) {
        Player player1 = playerRepository.findById(matchDTO.getPlayer1Id())
                .orElseThrow(() -> new RuntimeException("Первый игрок не найден"));
        Player player2 = playerRepository.findById(matchDTO.getPlayer2Id())
                .orElseThrow(() -> new RuntimeException("Второй игрок не найден"));
        CategoryMatch category = categoryMatchRepository.findById(matchDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Категория не найдена"));

        Match match = new Match();
        match.setStatus(matchDTO.getStatus());
        match.setStartTime(matchDTO.getStartTime());
        match.setPlayer1(player1);
        match.setPlayer2(player2);
        match.setCategory(category);

        if (matchDTO.getTournamentId() != null) {
            Tournament tournament = tournamentRepository.findById(matchDTO.getTournamentId())
                    .orElseThrow(() -> new RuntimeException("Турнир не найден"));
            match.setTournament(tournament);
        }

        Match savedMatch = matchRepository.save(match);
        return matchMapper.toDTO(savedMatch);
    }

    @Transactional
    public MatchDTO updateMatch(Long id, MatchDTO matchDTO) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Матч не найден"));

        if (matchDTO.getStatus() != null) {
            match.setStatus(matchDTO.getStatus());
        }
        if (matchDTO.getStartTime() != null) {
            match.setStartTime(matchDTO.getStartTime());
        }
        if (matchDTO.getPlayer1Id() != null) {
            Player player1 = playerRepository.findById(matchDTO.getPlayer1Id())
                    .orElseThrow(() -> new RuntimeException("Первый игрок не найден"));
            match.setPlayer1(player1);
        }
        if (matchDTO.getPlayer2Id() != null) {
            Player player2 = playerRepository.findById(matchDTO.getPlayer2Id())
                    .orElseThrow(() -> new RuntimeException("Второй игрок не найден"));
            match.setPlayer2(player2);
        }
        if (matchDTO.getCategoryId() != null) {
            CategoryMatch category = categoryMatchRepository.findById(matchDTO.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Категория не найдена"));
            match.setCategory(category);
        }
        if (matchDTO.getWinnerId() != null) {
            Player winner = playerRepository.findById(matchDTO.getWinnerId())
                    .orElseThrow(() -> new RuntimeException("Победитель не найден"));
            match.setWinner(winner);
        }

        Match savedMatch = matchRepository.save(match);
        return matchMapper.toDTO(savedMatch);
    }

    @Transactional
    public void deleteMatch(Long id) {
        if (!matchRepository.existsById(id)) {
            throw new RuntimeException("Матч не найден");
        }
        matchRepository.deleteById(id);
    }
}

