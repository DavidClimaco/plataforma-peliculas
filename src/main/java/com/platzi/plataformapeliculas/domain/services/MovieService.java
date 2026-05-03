package com.platzi.plataformapeliculas.domain.services;

import com.platzi.plataformapeliculas.domain.dto.MovieDto;
import com.platzi.plataformapeliculas.domain.dto.MovieUpdateDto;
import com.platzi.plataformapeliculas.domain.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    public List<MovieDto> getAll(){
        return this.movieRepository.getAll();
    }

    public MovieDto getById(Long id){
        return this.movieRepository.getById(id);
    }

    public MovieDto add(MovieDto movieDto){
        return this.movieRepository.save(movieDto);
    }

    public MovieDto update(Long id, MovieUpdateDto movieUpdateDto){
        return this.movieRepository.update(id, movieUpdateDto);
    }

    public boolean delete(Long id){
        MovieDto movieDto = this.movieRepository.deleteById(id);
        return movieDto == null;
    }
}
