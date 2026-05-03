package com.platzi.plataformapeliculas.persistence.crud;

import com.platzi.plataformapeliculas.persistence.entity.MovieEntity;
import org.springframework.data.repository.CrudRepository;

public interface CrudMovieEntity extends CrudRepository<MovieEntity, Long> {
    MovieEntity findByTitle(String title);
}
