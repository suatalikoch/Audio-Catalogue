package services;

import models.Category;
import models.Genre;
import models.Media;
import models.Playlist;
import utils.Logger;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CatalogueManager {
    private List<Media> mediaItems;
    private List<Playlist> playlists;

    public CatalogueManager() {
        this.mediaItems = new ArrayList<>();
        this.playlists = new ArrayList<>();
    }

    public void addMedia(Media media) {
        mediaItems.add(media);
        Logger.info("Media successfully added.");
    }
    public void addMediaToPlaylist(String playlistId, String mediaId) {
        Playlist playlist = getPlaylist(playlistId);
        Media media = getMedia(mediaId);

        if (playlist == null) {
            Logger.error("Playlist with id " + playlistId + " not found");

            return;
        }

        if (media == null) {
            Logger.error("Media with id " + mediaId + " not found");

            return;
        }

        playlist.addMedia(media);
        Logger.info("Media successfully added to playlist.");
    }

    public void removeMedia(String mediaId) {
        Media media = mediaItems
                .stream()
                .filter(i -> i.getId().equals(mediaId))
                .findFirst()
                .orElse(null);

        if (media == null) {
            Logger.error("Media with id " + mediaId + " not found");

            return;
        }

        mediaItems.remove(media);
        Logger.info("Media successfully removed.");
    }
    public void removeMediaFromPlaylist(String playlistId, String mediaId) {
        Playlist playlist = getPlaylist(playlistId);
        Media media = getMedia(mediaId);

        if (playlist == null) {
            Logger.error("Playlist with id " + playlistId + " not found");

            return;
        }

        if (media == null) {
            Logger.error("Media with id " + mediaId + " not found");

            return;
        }

        playlist.removeMedia(media);
        Logger.info("Media successfully removed from playlist.");
    }

    public void createPlaylist(Playlist playlist) {
        addMedia(playlist);
        Logger.info("Playlist successfully added.");
    }

    public void saveCatalogue() {
        BinaryFileManager.saveToFile(BinaryFileManager.CATALOGUE_FILE, mediaItems);
    }
    public void savePlaylist() {
        BinaryFileManager.saveToFile(BinaryFileManager.PLAYLISTS_FILE, playlists);
    }

    public void loadCatalogue() {
        mediaItems = BinaryFileManager.loadFromFile(BinaryFileManager.CATALOGUE_FILE);
    }
    public void loadPlaylist() {
        playlists = BinaryFileManager.loadFromFile(BinaryFileManager.PLAYLISTS_FILE);
    }

    public void printAllMedia() {
        Logger.info("--- Catalogue ---");

        if (mediaItems == null || mediaItems.isEmpty()) {
            Logger.info("(Empty)");

            return;
        }

        for (Media media : getAllMedia()) {
            Logger.info(media);
        }
    }
    public void printMedia(List<Media> mediaItems) {
        Logger.info("--- Catalogue ---");

        if (mediaItems == null || mediaItems.isEmpty()) {
            Logger.info("(Empty)");

            return;
        }

        for (Media media : mediaItems) {
            Logger.info(media);
        }
    }

    public List<Media> searchByAttribute(String query) {
        String queryLowercase = query.toLowerCase();

        return mediaItems
                .stream()
                .filter(media -> media.getTitle().toLowerCase().contains(queryLowercase)
                        || media.getAuthor().contains(queryLowercase)
                        || media.getGenre().toString().contains(queryLowercase)
                        || media.getCategory().toString().contains(queryLowercase))
                .toList();
    }

    public List<Media> filterByTitle(String title) {
        return mediaItems
                .stream()
                .filter(media -> media.getTitle().equals(title))
                .toList();
    }
    public List<Media> filterByAuthor(String author) {
        return mediaItems
                .stream()
                .filter(media -> media.getAuthor().equals(author))
                .toList();
    }
    public List<Media> filterByGenre(Genre genre) {
        return mediaItems
                .stream()
                .filter(media -> media.getGenre() == genre)
                .toList();
    }
    public List<Media> filterByDuration(Duration duration) {
        return mediaItems
                .stream()
                .filter(media -> media.getDuration() == duration)
                .toList();
    }
    public List<Media> filterByCategory(Category category) {
        return mediaItems
                .stream()
                .filter(media -> media.getCategory() == category)
                .toList();
    }
    public List<Media> filterByYearOfPublication(int yearOfPublication) {
        return mediaItems
                .stream()
                .filter(media -> media.getYearOfPublication() == yearOfPublication)
                .toList();
    }

    public List<Media> getAllMedia() {
        return mediaItems;
    }
    public List<Playlist> getAllPlaylists() {
        return playlists;
    }
    public Playlist getPlaylist(String playlistId) {
        return (Playlist) mediaItems
                .stream()
                .filter(media -> media.getId().equals(playlistId))
                .findFirst()
                .orElse(null);
    }
    public Media getMedia(String mediaId) {
        return mediaItems
                .stream()
                .filter(media -> media.getId().equals(mediaId))
                .findFirst()
                .orElse(null);
    }

    public void sortCatalogueByAlphabeticalOrder() {
        mediaItems.sort(Comparator.comparing(Media::getTitle));
        Logger.info("Catalogue successfully sorted by title.");
    }
    public void sortByAlphabeticalOrder(String playlistId) {
        Playlist playlist = (Playlist) mediaItems
                .stream()
                .filter(media -> media.getId().equals(playlistId))
                .findFirst()
                .orElse(null);

        if (playlist == null) {
            Logger.error("Playlist not found");

            return;
        }

        playlist.getMediaItems().sort(Comparator.comparing(Media::getTitle));
        Logger.info("Playlist successfully sorted by title.");
    }
}
