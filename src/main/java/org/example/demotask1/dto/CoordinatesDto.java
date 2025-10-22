package org.example.demotask1.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CoordinatesDto {

        @NotNull(message = "Отсутствует широта.")
        @Min(value = -90, message = "Широта должна быть >= -90.")
        @Max(value = 90, message = "Широта должна быть <= 90.")
        private double latitude;

        @NotNull(message = "Отсутствует долгота.")
        @Min(value = -180, message = "Долгота должна быть >= -180.")
        @Max(value = 180, message = "Долгота должна быть <= 180.")
        private double longitude;

        @NotNull(message = "Отсутствует высота.")
        @Min(value = 0, message = "Высота должна быть положительной.")
        private double altitude;

}
