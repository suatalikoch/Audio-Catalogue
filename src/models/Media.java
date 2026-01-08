package models;

import java.io.Serial;
import java.io.Serializable;
import java.time.Duration;
import java.util.UUID;

public abstract class Media implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String id;

    private String title;
    private String author;
    private Genre genre;
    private Duration duration;
    private Category category;
    private int yearOfPublication;

    protected Media(String title, String author, Genre genre, Duration duration, Category category, int yearOfPublication) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.duration = duration;
        this.category = category;
        this.yearOfPublication = yearOfPublication;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s | %s | %s | %ss | %s | %s", this.getClass().getSimpleName().toUpperCase(), id, title, author, genre, duration.getSeconds(), category, yearOfPublication);
    }

    public String getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public Genre getGenre() {
        return genre;
    }
    public Duration getDuration() {
        return duration;
    }
    public Category getCategory() {
        return category;
    }
    public int getYearOfPublication() {
        return yearOfPublication;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setGenre(Genre genre) {
        this.genre = genre;
    }
    public void setDuration(Duration duration) {
        this.duration = duration;
    }
    public void setCategory(Category category) {
        this.category = category;
    }
    public void setYearOfPublication(int yearOfPublication) {
        this.yearOfPublication = yearOfPublication;
    }
}
