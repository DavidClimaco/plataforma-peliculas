package com.platzi.plataformapeliculas.domain.repository;

import com.platzi.plataformapeliculas.domain.dto.MovieDto;
import com.platzi.plataformapeliculas.domain.dto.MovieUpdateDto;

import java.util.List;

public interface MovieRepository {
    List<MovieDto> getAll();
    MovieDto getById(Long id);
    MovieDto save(MovieDto movieDto);
    MovieDto update(Long id, MovieUpdateDto movieDto);
    MovieDto deleteById(Long id);
}
