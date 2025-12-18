package com.example.demo.model;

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
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_match")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private MatchStatus status;

    @Column(name = "start_time")
    private LocalDateTime startTime;

    @OneToOne
    @JoinColumn(name = "winner_id", referencedColumnName = "id_player")
    private Player winner;

    @ManyToOne
    @JoinColumn(name = "player1_id", referencedColumnName = "id_player")
    private Player player1;

    @ManyToOne
    @JoinColumn(name = "player2_id", referencedColumnName = "id_player")
    private Player player2;

    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id_category_match")
    private CategoryMatch category;

    @ManyToOne
    @JoinColumn(name = "tournament_id", referencedColumnName = "id_tournament")
    private Tournament tournament;
}
