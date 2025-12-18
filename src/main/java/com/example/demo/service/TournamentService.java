package com.example.demo.service;

import com.example.demo.mapper.TournamentMapper;
import com.example.demo.model.CategoryMatch;
import com.example.demo.model.Player;
import com.example.demo.model.Tournament;
import com.example.demo.model.TournamentStatus;
import com.example.demo.modeldto.TournamentDTO;
import com.example.demo.repository.CategoryMatchRepository;
import com.example.demo.repository.PlayerRepository;
import com.example.demo.repository.TournamentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TournamentService {
    private final TournamentRepository tournamentRepository;
    private final CategoryMatchRepository categoryMatchRepository;
    private final PlayerRepository playerRepository;
    private final TournamentMapper tournamentMapper;

    public List<TournamentDTO> getAllTournaments() {
        return tournamentRepository.findAll().stream()
                .map(tournamentMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<TournamentDTO> getTournamentById(Long id) {
        return tournamentRepository.findById(id)
                .map(tournamentMapper::toDTO);
    }

    public List<TournamentDTO> getTournamentsByStatus(TournamentStatus status) {
        return tournamentRepository.findByStatus(status).stream()
                .map(tournamentMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TournamentDTO> getTournamentsByCategory(Long categoryId) {
        return tournamentRepository.findByCategory_Id(categoryId).stream()
                .map(tournamentMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TournamentDTO> getTournamentsByDateRange(LocalDateTime start, LocalDateTime end) {
        return tournamentRepository.findByStartDateBetween(start, end).stream()
                .map(tournamentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public TournamentDTO createTournament(TournamentDTO tournamentDTO) {
        CategoryMatch category = categoryMatchRepository.findById(tournamentDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Категория не найдена"));

        Tournament tournament = Tournament.builder()
                .name(tournamentDTO.getName())
                .description(tournamentDTO.getDescription())
                .startDate(tournamentDTO.getStartDate())
                .endDate(tournamentDTO.getEndDate())
                .prizePool(tournamentDTO.getPrizePool())
                .status(tournamentDTO.getStatus())
                .category(category)
                .build();

        Tournament savedTournament = tournamentRepository.save(tournament);
        return tournamentMapper.toDTO(savedTournament);
    }

    @Transactional
    public TournamentDTO updateTournament(Long id, TournamentDTO tournamentDTO) {
        Tournament tournament = tournamentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Турнир не найден"));

        if (tournamentDTO.getName() != null) {
            tournament.setName(tournamentDTO.getName());
        }
        if (tournamentDTO.getDescription() != null) {
            tournament.setDescription(tournamentDTO.getDescription());
        }
        if (tournamentDTO.getStartDate() != null) {
            tournament.setStartDate(tournamentDTO.getStartDate());
        }
        if (tournamentDTO.getEndDate() != null) {
            tournament.setEndDate(tournamentDTO.getEndDate());
        }
        if (tournamentDTO.getPrizePool() != null) {
            tournament.setPrizePool(tournamentDTO.getPrizePool());
        }
        if (tournamentDTO.getStatus() != null) {
            tournament.setStatus(tournamentDTO.getStatus());
        }
        if (tournamentDTO.getCategoryId() != null) {
            CategoryMatch category = categoryMatchRepository.findById(tournamentDTO.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Категория не найдена"));
            tournament.setCategory(category);
        }
        if (tournamentDTO.getWinnerId() != null) {
            Player winner = playerRepository.findById(tournamentDTO.getWinnerId())
                    .orElseThrow(() -> new RuntimeException("Победитель не найден"));
            tournament.setWinner(winner);
        }

        Tournament savedTournament = tournamentRepository.save(tournament);
        return tournamentMapper.toDTO(savedTournament);
    }

    @Transactional
    public void deleteTournament(Long id) {
        if (!tournamentRepository.existsById(id)) {
            throw new RuntimeException("Турнир не найден");
        }
        tournamentRepository.deleteById(id);
    }
}

