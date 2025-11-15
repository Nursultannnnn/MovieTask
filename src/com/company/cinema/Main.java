package com.company.cinema;

import com.company.cinema.service.MovieService;
import com.company.cinema.service.impl.MovieServiceImpl;
import com.company.cinema.entity.Movie;
import com.company.cinema.enums.Genre;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MovieService movieService = new MovieServiceImpl();

        boolean isTrue = true;
        while (isTrue) {
            System.out.println("\n ***СИСТЕМА УПРАВЛЕНИЯ ФИЛЬМАМИ***");
            System.out.println(" 1 Добавить фильм");
            System.out.println(" 2 Найти фильм по ID");
            System.out.println(" 3 Показать все фильмы");
            System.out.println(" 4 Обновить фильм");
            System.out.println(" 5 Удалить фильм");
            System.out.println(" 6 Выход");
            System.out.print("Выберите пункт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addMovie(movieService, scanner);
                case 2 -> getMovieById(movieService, scanner);
                case 3 -> showAllMovies(movieService);
                case 4 -> updateMovie(movieService, scanner);
                case 5 -> deleteMovie(movieService, scanner);
                case 6 -> {
                    isTrue = false;
                    System.out.println(" Вы вышли из программы.");
                }
                default -> System.out.println(" Неверный выбор");
            }
        }
        scanner.close();
    }

    private static void addMovie(MovieService service, Scanner scanner) {
        try {
            System.out.print("Введите ID фильма: ");
            Long id = scanner.nextLong();
            scanner.nextLine();

            System.out.print("Введите название фильма: ");
            String name = scanner.nextLine();

            System.out.print("Введите режиссера: ");
            String director = scanner.nextLine();

            System.out.print("Введите страну: ");
            String country = scanner.nextLine();

            System.out.print("Введите год выпуска: ");
            int releaseYear = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Выберите жанр:");
            for (Genre genre : Genre.values()) {
                System.out.println("- " + genre);
            }
            System.out.print("Введите жанр: ");
            String genreInput = scanner.nextLine().toUpperCase();
            Genre genre = Genre.valueOf(genreInput);

            Movie movie = new Movie(id, name, director, country, releaseYear, genre);
            String result = service.createMovie(movie);
            System.out.println(result);

        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }
    }

    private static void getMovieById(MovieService service, Scanner scanner) {
        try {
            System.out.print("Введите ID фильма: ");
            Long id = scanner.nextLong();
            scanner.nextLine();

            Movie movie = service.getMovieById(id);
            if (movie != null) {
                System.out.println(" Найден фильм: " + movie);
            } else {
                System.out.println(" Фильм не найден");
            }
        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }
    }

    private static void showAllMovies(MovieService service) {
        try {
            Movie[] movies = service.getAllMovies();
            if (movies.length == 0) {
                System.out.println(" Список фильмов пуст");
            } else {
                System.out.println(" **ВСЕ ФИЛЬМЫ** (" + movies.length + "):");
                for (Movie movie : movies) {
                    System.out.println(movie);  // Каждый фильм на новой строке
                }
            }
        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }
    }

    private static void updateMovie(MovieService service, Scanner scanner) {
        try {
            System.out.print("Введите ID фильма для обновления: ");
            Long id = scanner.nextLong();
            scanner.nextLine();

            Movie existing = service.getMovieById(id);
            if (existing == null) {
                System.out.println(" Фильм с ID " + id + " не найден");
                return;
            }

            System.out.print("Введите новое название: ");
            String name = scanner.nextLine();

            System.out.print("Введите нового режиссера: ");
            String director = scanner.nextLine();

            System.out.print("Введите новую страну: ");
            String country = scanner.nextLine();

            System.out.print("Введите новый год выпуска: ");
            int releaseYear = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Выберите новый жанр:");
            for (Genre genre : Genre.values()) {
                System.out.println("- " + genre);
            }
            System.out.print("Введите жанр: ");
            String genreInput = scanner.nextLine().toUpperCase();
            Genre genre = Genre.valueOf(genreInput);

            Movie updatedMovie = new Movie(id, name, director, country, releaseYear, genre);
            String result = service.updateMovie(id, updatedMovie);
            System.out.println(result);

        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }
    }

    private static void deleteMovie(MovieService service, Scanner scanner) {
        try {
            System.out.print("Введите ID фильма для удаления: ");
            Long id = scanner.nextLong();
            scanner.nextLine();

            service.deleteMovieById(id);
            System.out.println(" Фильм успешно удален"); // Добавили сообщение

        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }
    }
}