package com.example.demo.modeldto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.demo.model.BetStatus;
import com.example.demo.model.BetType;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BetDTO {
    private Long id;

    @NotNull(message = "ID пользователя не может быть пустым")
    @Positive(message = "ID пользователя должен быть положительным числом")
    private Long userId;

    private String userLogin;
    private Long matchId;
    private Long tournamentId;
    private String tournamentName;
    private Long selectedPlayerId;
    private String selectedPlayerName;

    @NotNull(message = "Тип ставки не может быть пустым")
    private BetType betType;

    @NotNull(message = "Сумма ставки не может быть пустой")
    @DecimalMin(value = "0.01", message = "Сумма ставки должна быть не менее 0.01")
    @Digits(integer = 15, fraction = 2, message = "Сумма ставки должна иметь максимум 15 цифр и 2 знака после запятой")
    private BigDecimal amount;

    @NotNull(message = "Коэффициент не может быть пустым")
    @DecimalMin(value = "1.01", message = "Коэффициент должен быть не менее 1.01")
    @Digits(integer = 3, fraction = 2, message = "Коэффициент должен иметь максимум 3 цифры и 2 знака после запятой")
    private BigDecimal odds;

    private BigDecimal potentialWin;
    private LocalDateTime placedAt;
    private BetStatus betStatus;
}

