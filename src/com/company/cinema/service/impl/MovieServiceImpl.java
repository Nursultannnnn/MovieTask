package com.company.cinema.service.impl;

import com.company.cinema.service.MovieService;
import com.company.cinema.entity.Movie;

public class MovieServiceImpl implements MovieService {
    private Movie[] movies = new Movie[5];
    private int count = 0;

    @Override
    public String createMovie(Movie movie) {
        try {
            if (count >= movies.length) {
                Movie[] newArray = new Movie[movies.length * 2];
                for (int i = 0; i < count; i++) {
                    newArray[i] = movies[i];
                }
                movies = newArray;
            }


            for (int i = 0; i < count; i++) {
                if (movies[i] != null && movies[i].getId().equals(movie.getId())) {
                    return " Фильм с ID " + movie.getId() + " уже существует";
                }
            }

            movies[count++] = movie;
            return "фильм " + movie.getName() + " успешно добавлен";

        } catch (Exception e) {
            return " Ошибка при добавлении фильма: " + e.getMessage();
        }
    }


    @Override
    public Movie getMovieById(Long id) {
        try {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("ID не может быть null или меньше 1");
            }

            for (int i = 0; i < count; i++) {
                Movie movie = movies[i];
                if (movie != null && movie.getId().equals(id)) {
                    return movie;
                }
            }
            throw new RuntimeException("Фильм с ID " + id + " не найден");

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Movie[] getAllMovies() {
        Movie[] result = new Movie[count];
        for (int i = 0; i < count; i++) {
            result[i] = movies[i];
        }
        return result;
    }

    @Override
    public String updateMovie(Long id, Movie newMovie) {
        try {
            for (int i = 0; i < count; i++) {
                if (movies[i] != null && movies[i].getId().equals(id)) {
                    newMovie.setId(id);
                    movies[i] = newMovie;
                    return " Фильм с ID " + id + " успешно обновлен!";
                }
            }
            return " Фильм с ID " + id + " не найден!";

        } catch (Exception e) {
            return " Ошибка при обновлении: " + e.getMessage();
        }
    }

    @Override
    public void deleteMovieById(Long id) {
        try {
            int index = -1;

            for (int i = 0; i < count; i++) {
                if (movies[i] != null && movies[i].getId().equals(id)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                throw new RuntimeException("Фильм с ID " + id + " не найден");
            }

            for (int i = index; i < count - 1; i++) {
                movies[i] = movies[i + 1];
            }

            movies[count - 1] = null;
            count--;
            System.out.println(" Фильм с ID " + id + " успешно удален!");

        } catch (Exception e) {
            System.out.println(" Ошибка при удалении: " + e.getMessage());
        }
    }
}