package com.example.demo.modeldto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.demo.model.TransactionStatus;
import com.example.demo.model.TransactionType;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDTO {
    private Long id;

    @NotNull(message = "ID пользователя не может быть пустым")
    @Positive(message = "ID пользователя должен быть положительным числом")
    private Long userId;

    private String userLogin;

    @NotNull(message = "Тип транзакции не может быть пустым")
    private TransactionType transactionType;

    @NotNull(message = "Сумма транзакции не может быть пустой")
    @DecimalMin(value = "0.01", message = "Сумма транзакции должна быть не менее 0.01")
    @Digits(integer = 15, fraction = 2, message = "Сумма транзакции должна иметь максимум 15 цифр и 2 знака после запятой")
    private BigDecimal amount;

    @Size(max = 500, message = "Описание транзакции не должно превышать 500 символов")
    private String description;

    private LocalDateTime createdAt;
    private TransactionStatus status;
}

