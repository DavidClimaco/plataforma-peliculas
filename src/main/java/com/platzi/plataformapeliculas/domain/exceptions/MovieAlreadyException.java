package com.platzi.plataformapeliculas.domain.exceptions;

public class MovieAlreadyException extends RuntimeException {

    public MovieAlreadyException(String movieTitle) {
        super("La película " + movieTitle + " ya existe en la base de datos");
    }
}
