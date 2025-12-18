package com.example.demo.modeldto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerDTO {
    private Long id;

    @NotBlank(message = "Имя игрока не может быть пустым")
    @Size(min = 2, max = 100, message = "Имя игрока должно содержать от 2 до 100 символов")
    private String name;

    @NotNull(message = "Рейтинг не может быть пустым")
    @Min(value = 0, message = "Рейтинг не может быть отрицательным")
    @Max(value = 10000, message = "Рейтинг не может превышать 10000")
    private Integer rating;
}

