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
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "tournaments")
public class Tournament {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tournament")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "description", length = 1000)
    private String description;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;

    @Column(name = "prize_pool", precision = 19, scale = 2)
    private java.math.BigDecimal prizePool;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private TournamentStatus status;

    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id_category_match")
    private CategoryMatch category;

    @ManyToOne
    @JoinColumn(name = "winner_id", referencedColumnName = "id_player", nullable = true)
    private Player winner; // Победитель турнира (заполняется после завершения)
}

