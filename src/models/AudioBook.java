package models;

import java.time.Duration;

public class AudioBook extends Media {
    public AudioBook(String title, String author, Genre genre, Duration duration, Category category, int yearOfPublication) {
        super(title, author, genre, duration, category, yearOfPublication);
    }
}
