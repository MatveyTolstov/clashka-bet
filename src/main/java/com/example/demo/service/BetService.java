package com.example.demo.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.mapper.BetMapper;
import com.example.demo.model.Bet;
import com.example.demo.model.BetStatus;
import com.example.demo.model.BetType;
import com.example.demo.model.Match;
import com.example.demo.model.Player;
import com.example.demo.model.Tournament;
import com.example.demo.model.User;
import com.example.demo.modeldto.BetDTO;
import com.example.demo.repository.BetRepository;
import com.example.demo.repository.MatchRepository;
import com.example.demo.repository.PlayerRepository;
import com.example.demo.repository.TournamentRepository;
import com.example.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BetService {
    private final BetRepository betRepository;
    private final UserRepository userRepository;
    private final MatchRepository matchRepository;
    private final TournamentRepository tournamentRepository;
    private final PlayerRepository playerRepository;
    private final BetMapper betMapper;

    public List<BetDTO> getAllBets() {
        return betRepository.findAll().stream()
                .map(betMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<BetDTO> getBetById(Long id) {
        return betRepository.findById(id)
                .map(betMapper::toDTO);
    }

    public List<BetDTO> getBetsByUser(Long userId) {
        return betRepository.findByUser_IdUser(userId).stream()
                .map(betMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<BetDTO> getBetsByMatch(Long matchId) {
        return betRepository.findByMatch_Id(matchId).stream()
                .map(betMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<BetDTO> getBetsByTournament(Long tournamentId) {
        return betRepository.findByTournament_Id(tournamentId).stream()
                .map(betMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<BetDTO> getBetsByStatus(BetStatus betStatus) {
        return betRepository.findByBetStatus(betStatus).stream()
                .map(betMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public BetDTO createBet(BetDTO betDTO) {
        User user = userRepository.findById(betDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        // Проверка баланса
        if (user.getBalance().compareTo(betDTO.getAmount()) < 0) {
            throw new RuntimeException("Недостаточно средств на балансе");
        }

        Bet bet = new Bet();
        bet.setUser(user);
        bet.setBetType(betDTO.getBetType());
        bet.setAmount(betDTO.getAmount());
        bet.setOdds(betDTO.getOdds());
        bet.setPlacedAt(LocalDateTime.now());
        bet.setBetStatus(BetStatus.PENDING);

        // Расчет потенциального выигрыша
        BigDecimal potentialWin = betDTO.getAmount().multiply(betDTO.getOdds());
        bet.setPotentialWin(potentialWin);

        // Установка матча или турнира в зависимости от типа ставки
        if (betDTO.getBetType() == BetType.MATCH) {
            if (betDTO.getMatchId() == null) {
                throw new RuntimeException("ID матча обязателен для ставки на матч");
            }
            Match match = matchRepository.findById(betDTO.getMatchId())
                    .orElseThrow(() -> new RuntimeException("Матч не найден"));
            bet.setMatch(match);
        } else if (betDTO.getBetType() == BetType.TOURNAMENT_WINNER) {
            if (betDTO.getTournamentId() == null) {
                throw new RuntimeException("ID турнира обязателен для ставки на турнир");
            }
            if (betDTO.getSelectedPlayerId() == null) {
                throw new RuntimeException("ID игрока обязателен для ставки на победителя турнира");
            }
            Tournament tournament = tournamentRepository.findById(betDTO.getTournamentId())
                    .orElseThrow(() -> new RuntimeException("Турнир не найден"));
            Player selectedPlayer = playerRepository.findById(betDTO.getSelectedPlayerId())
                    .orElseThrow(() -> new RuntimeException("Игрок не найден"));
            bet.setTournament(tournament);
            bet.setSelectedPlayer(selectedPlayer);
        }

        // Списание средств с баланса
        user.setBalance(user.getBalance().subtract(betDTO.getAmount()));
        userRepository.save(user);

        Bet savedBet = betRepository.save(bet);
        return betMapper.toDTO(savedBet);
    }

    @Transactional
    public BetDTO updateBetStatus(Long betId, BetStatus betStatus) {
        Bet bet = betRepository.findById(betId)
                .orElseThrow(() -> new RuntimeException("Ставка не найдена"));
        bet.setBetStatus(betStatus);

        // Если ставка выиграна, начисляем выигрыш
        if (betStatus == BetStatus.WON) {
            User user = bet.getUser();
            user.setBalance(user.getBalance().add(bet.getPotentialWin()));
            userRepository.save(user);
        }

        Bet savedBet = betRepository.save(bet);
        return betMapper.toDTO(savedBet);
    }

    @Transactional
    public void deleteBet(Long id) {
        Bet bet = betRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ставка не найдена"));

        // Если ставка еще не обработана, возвращаем средства
        if (bet.getBetStatus() == BetStatus.PENDING) {
            User user = bet.getUser();
            user.setBalance(user.getBalance().add(bet.getAmount()));
            userRepository.save(user);
        }

        betRepository.deleteById(id);
    }
}

