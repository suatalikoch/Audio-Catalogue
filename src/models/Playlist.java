package models;

import utils.Logger;

import java.io.Serial;
import java.io.Serializable;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Playlist extends Media {
    @Serial
    private static final long serialVersionUID = 1L;

    private final List<Media> mediaItems;

    public Playlist(String title, String author, Genre genre, Category category, int yearOfPublication) {
        super(title, author, genre, Duration.ZERO, category, yearOfPublication);

        this.mediaItems = new ArrayList<>();
    }

    public void addMedia(Media media) {
        mediaItems.add(media);
    }

    public void removeMedia(Media media) {
        mediaItems.remove(media);
    }

    public void printMedia() {
        Logger.info("--- Playlist ---");

        if (mediaItems.isEmpty()) {
            Logger.info("(Empty)");

            return;
        }

        for (Media media : mediaItems) {
            Logger.info(" -> " + media);
        }
    }

    public List<Media> getMediaItems() {
        return mediaItems;
    }
    @Override
    public Duration getDuration() {
        Duration duration = Duration.ZERO;

        for (Media media : mediaItems) {
            duration = duration.plus(media.getDuration());
        }

        return duration;
    }
}
