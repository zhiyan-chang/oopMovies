package com.example.oopmovies;

public class Movie {
    private String title;
    private Integer year;
    private String genre;
    private String poster;

    public Movie(String title, Integer year, String genre, String poster) {
        this.title = (title != null && !title.trim().isEmpty()) ? title : "Unknown Title";
        this.year = (year != null && year > 0) ? year : 0;
        this.genre = (genre != null && !genre.trim().isEmpty()) ? genre : "Unknown Genre";
        this.poster = (poster != null && !poster.trim().isEmpty()) ? poster : "no_poster";
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = (title != null && !title.trim().isEmpty()) ? title : "Unknown Title";
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = (year != null && year > 0) ? year : 0;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = (genre != null && !genre.trim().isEmpty()) ? genre : "Unknown Genre";
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = (poster != null && !poster.trim().isEmpty()) ? poster : "no_poster";
    }
}