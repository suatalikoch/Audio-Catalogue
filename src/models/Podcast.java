package models;

import java.time.Duration;

public class Podcast extends Media {
    public Podcast(String title, String author, Genre genre, Duration duration, Category category, int yearOfPublication) {
        super(title, author, genre, duration, category, yearOfPublication);
    }
}
