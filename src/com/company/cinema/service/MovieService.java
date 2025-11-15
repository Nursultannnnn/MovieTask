package com.company.cinema.service;

import com.company.cinema.entity.Movie;

public interface MovieService {
    String createMovie(Movie movie);
    Movie getMovieById(Long id);
    Movie[] getAllMovies();
    String updateMovie(Long id, Movie movie);
    void deleteMovieById(Long id);
}