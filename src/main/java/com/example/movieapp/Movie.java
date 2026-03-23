package com.example.movieapp;

public class Movie {

    String title;
    int year;
    String genre;

    public Movie(String title, int year, String genre) {
        if (title == null || title.equals("")) {
            this.title = "Unknown Title";
        } else {
            this.title = title;
        }

        if (year < 1888 || year > 2100) {
            this.year = 0;
        } else {
            this.year = year;
        }

        if (genre == null || genre.equals("")) {
            this.genre = "Unknown Genre";
        } else {
            this.genre = genre;
        }
    }

    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getGenre() { return genre; }
}