package com.platzi.plataformapeliculas.domain.dto;

import com.platzi.plataformapeliculas.domain.Genre;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record MovieUpdateDto(
        @NotBlank(message = "The title is obligatory")
        String title,

        @PastOrPresent(message = "Release date must be before current date")
        LocalDate releaseDate,

        @Min(value = 0, message = "The rating cannot be less than 0")
        @Max(value = 5, message = "The rating cannot be higher than 5")
        Double rating
) {
}
