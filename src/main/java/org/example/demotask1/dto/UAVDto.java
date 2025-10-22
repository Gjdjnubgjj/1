package org.example.demotask1.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UAVDto {

        @NotBlank(message = "Отсутствует модель БПЛА.")
        private String model;

        @NotNull(message = "Отсутствует скорость.")
        @Min(value = 0, message = "Скорость не может быть отрицательной.")
        private Double speed;

        @Valid
        @NotNull(message = "Отсутствуют координаты.")
        private CoordinatesDto coordinates;

        private String detectedBy;

    public UAVDto(CoordinatesDto coordinates, Double speed, String model) {
        this.coordinates = coordinates;
        this.speed = speed;
        this.model = model;
        this.detectedBy = "БПЛА остаётся незамеченным.";
    }
}
