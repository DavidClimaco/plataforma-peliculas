package com.platzi.plataformapeliculas.domain.dto;

import com.platzi.plataformapeliculas.domain.Genre;

import java.time.LocalDate;

public record MovieDto(
        Long id,
        String title,
        Integer duration,
        Genre genre,
        LocalDate releaseDate,
        Double rating
) {
}
