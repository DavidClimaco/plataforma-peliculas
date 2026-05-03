package com.platzi.plataformapeliculas.web.controllers;

import com.platzi.plataformapeliculas.domain.dto.MovieDto;
import com.platzi.plataformapeliculas.domain.dto.MovieUpdateDto;
import com.platzi.plataformapeliculas.domain.services.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@Tag(name = "Movies", description = "Operations about movies in Plataforma Películas")
public class MovieController {
    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    @Operation(
            summary = "Get all movies",
            description = "Return all the movies",
            responses = {
                    @ApiResponse(responseCode = "200"),
            }
    )
    public ResponseEntity<List<MovieDto>> getAll() {
        List<MovieDto> movies = (List<MovieDto>) this.movieService.getAll();
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get a movie by ID",
            description = "Return the movie with the ID match to the path variable",
            responses = {
                    @ApiResponse(responseCode = "200", description = "The movie has been found"),
                    @ApiResponse(responseCode = "404", description = "The movie was not found", content = @Content),
            }
    )
    public ResponseEntity<MovieDto> getById(@PathVariable @Parameter(description = "ID of the movie") Long id) {
        MovieDto movie = this.movieService.getById(id);

        if (movie == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(movie);
    }

    @PostMapping
    public ResponseEntity<MovieDto> add(@RequestBody @Valid MovieDto movieDto) {
        MovieDto movie = this.movieService.add(movieDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(movie);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> update(@PathVariable Long id, @RequestBody @Valid MovieUpdateDto movieUpdateDto) {
        MovieDto movie = this.movieService.update(id, movieUpdateDto);

        if (movie == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(movie);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MovieDto> delete(@PathVariable Long id) {
        boolean result = this.movieService.delete(id);

        if (result) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
