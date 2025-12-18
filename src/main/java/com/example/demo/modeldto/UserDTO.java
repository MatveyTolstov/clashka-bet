package com.example.demo.modeldto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long idUser;

    @NotBlank(message = "Логин не может быть пустым")
    @Size(min = 3, max = 50, message = "Логин должен содержать от 3 до 50 символов")
    private String login;

    @NotBlank(message = "Номер телефона не может быть пустым")
    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Номер телефона должен быть в правильном формате")
    private String number;

    @NotBlank(message = "Серия паспорта не может быть пустой")
    @Size(min = 2, max = 10, message = "Серия паспорта должна содержать от 2 до 10 символов")
    private String passportSeries;

    @NotBlank(message = "Номер паспорта не может быть пустым")
    @Size(min = 4, max = 20, message = "Номер паспорта должен содержать от 4 до 20 символов")
    private String passportNumber;

    private BigDecimal balance;

    private String password; // Пароль только для создания, не валидируется при чтении

    @NotNull(message = "ID роли не может быть пустым")
    @Positive(message = "ID роли должен быть положительным числом")
    private Long roleId;

    private String roleName;
}

