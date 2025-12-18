package com.example.demo.modeldto;

import java.time.LocalDateTime;

import com.example.demo.model.MatchStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchDTO {
    private Long id;

    @NotNull(message = "Статус матча не может быть пустым")
    private MatchStatus status;

    @NotNull(message = "Время начала матча не может быть пустым")
    private LocalDateTime startTime;

    private Long winnerId;
    private String winnerName;

    @NotNull(message = "ID первого игрока не может быть пустым")
    @Positive(message = "ID первого игрока должен быть положительным числом")
    private Long player1Id;

    private String player1Name;

    @NotNull(message = "ID второго игрока не может быть пустым")
    @Positive(message = "ID второго игрока должен быть положительным числом")
    private Long player2Id;

    private String player2Name;

    @NotNull(message = "ID категории не может быть пустым")
    @Positive(message = "ID категории должен быть положительным числом")
    private Long categoryId;

    private String categoryName;
    private Long tournamentId;
    private String tournamentName;
}

