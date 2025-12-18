package com.example.demo.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "bets")
public class Bet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bet")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id_user")
    private User user;

    @ManyToOne
    @JoinColumn(name = "match_id", referencedColumnName = "id_match", nullable = true)
    private Match match;

    @ManyToOne
    @JoinColumn(name = "tournament_id", referencedColumnName = "id_tournament", nullable = true)
    private Tournament tournament;

    @ManyToOne
    @JoinColumn(name = "selected_player_id", referencedColumnName = "id_player", nullable = true)
    private Player selectedPlayer; // Для ставок на победителя турнира

    @Enumerated(EnumType.STRING)
    @Column(name = "bet_type")
    private BetType betType; // MATCH или TOURNAMENT_WINNER

    @Column(name = "amount", precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(name = "odds", precision = 5, scale = 2)
    private BigDecimal odds;

    @Column(name = "potential_win", precision = 19, scale = 2)
    private BigDecimal potentialWin;

    @Column(name = "placed_at")
    private LocalDateTime placedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "bet_status")
    private BetStatus betStatus;
}
