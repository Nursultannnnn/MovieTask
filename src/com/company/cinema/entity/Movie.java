package com.company.cinema.entity;

import com.company.cinema.enums.Genre;

public class Movie {
    private Long id;
    private String name;
    private String director;
    private String country;
    private int releaseYear;
    private Genre genre;

    public Movie() {
    }

    public Movie(Long id, String name, String director, String country, int releaseYear, Genre genre) {
        this.id = id;
        this.name = name;
        this.director = director;
        this.country = country;
        this.releaseYear = releaseYear;
        this.genre = genre;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }

    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }

    @Override
    public String toString() {
        return "Movie{id=" + id +
                ", name='" + name + '\'' +
                ", director='" + director + '\'' +
                ", country='" + country + '\'' +
                ", releaseYear=" + releaseYear +
                ", genre=" + genre + '}';
    }
}