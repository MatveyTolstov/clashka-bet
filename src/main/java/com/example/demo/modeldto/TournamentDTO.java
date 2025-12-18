package com.example.demo.modeldto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.demo.model.TournamentStatus;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TournamentDTO {
    private Long id;

    @NotBlank(message = "Название турнира не может быть пустым")
    @Size(min = 3, max = 200, message = "Название турнира должно содержать от 3 до 200 символов")
    private String name;

    @Size(max = 1000, message = "Описание турнира не должно превышать 1000 символов")
    private String description;

    @NotNull(message = "Дата начала турнира не может быть пустой")
    @Future(message = "Дата начала турнира должна быть в будущем")
    private LocalDateTime startDate;

    @NotNull(message = "Дата окончания турнира не может быть пустой")
    @Future(message = "Дата окончания турнира должна быть в будущем")
    private LocalDateTime endDate;

    @NotNull(message = "Призовой фонд не может быть пустым")
    @DecimalMin(value = "0.01", message = "Призовой фонд должен быть не менее 0.01")
    @Digits(integer = 15, fraction = 2, message = "Призовой фонд должен иметь максимум 15 цифр и 2 знака после запятой")
    private BigDecimal prizePool;

    @NotNull(message = "Статус турнира не может быть пустым")
    private TournamentStatus status;

    @NotNull(message = "ID категории не может быть пустым")
    @Positive(message = "ID категории должен быть положительным числом")
    private Long categoryId;

    private String categoryName;
    private Long winnerId;
    private String winnerName;
}

