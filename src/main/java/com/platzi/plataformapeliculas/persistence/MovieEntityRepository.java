package com.platzi.plataformapeliculas.persistence;

import com.platzi.plataformapeliculas.domain.dto.MovieDto;
import com.platzi.plataformapeliculas.domain.dto.MovieUpdateDto;
import com.platzi.plataformapeliculas.domain.exceptions.MovieAlreadyException;
import com.platzi.plataformapeliculas.domain.repository.MovieRepository;
import com.platzi.plataformapeliculas.persistence.crud.CrudMovieEntity;
import com.platzi.plataformapeliculas.persistence.entity.MovieEntity;
import com.platzi.plataformapeliculas.persistence.mapper.MovieMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public class MovieEntityRepository implements MovieRepository {
    private CrudMovieEntity crudMovieEntity;
    private MovieMapper movieMapper;

    public MovieEntityRepository(CrudMovieEntity crudMovieEntity, MovieMapper movieMapper) {
        this.crudMovieEntity = crudMovieEntity;
        this.movieMapper = movieMapper;
    }

    @Override
    public List<MovieDto> getAll() {
        return this.movieMapper.toDto(this.crudMovieEntity.findAll());
    }

    @Override
    public MovieDto getById(Long id) {
        return this.movieMapper.toDto(this.crudMovieEntity.findById(id).orElse(null));
    }

    @Override
    public MovieDto save(MovieDto movieDto) {
        if (this.crudMovieEntity.findByTitle(movieDto.title()) != null) {
            throw new MovieAlreadyException(movieDto.title());
        }

        MovieEntity movieEntity = this.movieMapper.toEntity(movieDto);
        movieEntity.setState("D");

        return this.movieMapper.toDto(this.crudMovieEntity.save(movieEntity));
    }

    @Override
    public MovieDto update(Long id, MovieUpdateDto movieUpdateDto) {
        MovieEntity movieEntity = this.crudMovieEntity.findById(id).orElse(null);

        if (movieEntity == null) return null;

        //Update info
        this.movieMapper.updateMovieEntity(movieUpdateDto, movieEntity);

        return this.movieMapper.toDto(this.crudMovieEntity.save(movieEntity));
    }

    @Override
    public MovieDto deleteById(Long id) {
        MovieEntity movieEntity = this.crudMovieEntity.findById(id).orElse(null);
        if (movieEntity == null) return null;

        this.crudMovieEntity.delete(movieEntity);
        return this.movieMapper.toDto(movieEntity);
    }
}
