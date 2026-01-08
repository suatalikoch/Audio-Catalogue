import models.*;
import services.CatalogueManager;
import utils.Logger;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

public class CommandLineInterface {
    private final Scanner scanner;
    private final CatalogueManager catalogueManager;

    public CommandLineInterface(CatalogueManager catalogueManager) {
        this.catalogueManager = catalogueManager;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> handleMedia();
                case "2" -> handleCatalogue();
                case "3" -> handlePlaylist();
                case "0" -> {
                    handleExit();
                    running = false;
                }
                default -> Logger.warning("Invalid option. Please try again.");
            }
        }
    }

    private void printMenu() {
        Logger.info("+--------------------------------+");
        Logger.info("|      AUDIO CATALOGUE MENU      |");
        Logger.info("+--------------------------------+");
        Logger.info("[1] Media");
        Logger.info("[2] Catalogue");
        Logger.info("[3] Playlist");
        Logger.info("[0] Exit");
        Logger.prompt("Choose option");
    }

    private void handleMedia() {
        Logger.prompt("[A] Add, [R] Remove, [S] Search, [F] Filter, [L] List, [M] Sort");
        String query = scanner.nextLine();

        switch (query) {
            case "A" -> handleAddItem();
            case "R" -> handleRemoveItem();
            case "S" -> handleSearch();
            case "F" -> {
                Logger.prompt("[T] Title, [A] Author, [G] Genre, [D] Duration, [C] Category, [Y] Year Of Publication");
                String queryInner = scanner.nextLine();

                switch (queryInner) {
                    case "T" -> {
                        Logger.prompt("Title");
                        String filter = scanner.nextLine();

                        catalogueManager.printMedia(catalogueManager.filterByTitle(filter));
                    }
                    case "A" -> {
                        Logger.prompt("Author");
                        String author = scanner.nextLine();

                        catalogueManager.printMedia(catalogueManager.filterByAuthor(author));
                    }
                    case "G" -> {
                        Logger.prompt("Genre");
                        Genre genre = Genre.fromString(scanner.nextLine());

                        catalogueManager.printMedia(catalogueManager.filterByGenre(genre));
                    }
                    case "D" -> {
                        Logger.prompt("Duration");
                        int durationSeconds = readInt();
                        Duration duration = Duration.ofSeconds(durationSeconds);

                        catalogueManager.printMedia(catalogueManager.filterByDuration(duration));
                    }
                    case "C" -> {
                        Logger.prompt("Category");
                        Category category = Category.fromString(scanner.nextLine());

                        catalogueManager.printMedia(catalogueManager.filterByCategory(category));
                    }
                    case "Y" -> {
                        Logger.prompt("Year Of Publication");
                        int year = readInt();

                        catalogueManager.printMedia(catalogueManager.filterByYearOfPublication(year));
                    }
                }
            }
            case "L" -> catalogueManager.printAllMedia();
            case "M" -> catalogueManager.sortCatalogueByAlphabeticalOrder();
            default ->  Logger.warning("Invalid option. Please try again.");
        }
    }

    private void handleCatalogue() {
        Logger.prompt("[S] Save, [L] Load");
        String query = scanner.nextLine();

        switch (query) {
            case "S" -> catalogueManager.saveCatalogue();
            case "L" -> catalogueManager.loadCatalogue();
            default ->  Logger.warning("Invalid option. Please try again.");
        }
    }

    private void handlePlaylist() {
        Logger.prompt("[C] Create, [S] Select");
        String query = scanner.nextLine();

        switch (query) {
            case "C" -> {
                createPlaylist();
            }
            case "S" -> {
                Logger.prompt("Playlist UUID");
                String playlistId = scanner.nextLine();

                Playlist playlist = (Playlist) catalogueManager.getAllMedia()
                        .stream()
                        .filter(media -> media.getId().equals(playlistId))
                        .findFirst()
                        .orElse(null);

                if (playlist == null) {
                    Logger.error("Playlist could not be found.");

                    return;
                }

                Logger.info("Selected Playlist UUID: " + playlist.getId());
                Logger.prompt("[S] Save, [L] Load, [A] Add, [R] Remove, [T] List, [M] Sort");
                String queryInner = scanner.nextLine();

                switch (queryInner) {
                    case "S" -> catalogueManager.savePlaylist();
                    case "L" -> catalogueManager.loadPlaylist();
                    case "A" -> {
                        Logger.prompt("Media UUID");
                        String mediaId = scanner.nextLine();

                        catalogueManager.addMediaToPlaylist(playlistId, mediaId);
                    }
                    case "R" -> {
                        Logger.prompt("Media UUID");
                        String mediaId = scanner.nextLine();

                        catalogueManager.removeMediaFromPlaylist(playlistId, mediaId);
                    }
                    case "T" -> playlist.printMedia();
                    case "M" -> catalogueManager.sortByAlphabeticalOrder(playlistId);
                    default -> Logger.warning("Invalid option. Please try again.");
                }
            }
            default -> Logger.warning("Invalid option. Please try again.");
        }
    }

    private void handleAddItem() {
        Logger.prompt("Select Type: [S] Song, [P] Podcast, [A] Audio Book, [B] Album, [L] Playlist");
        String type = scanner.nextLine().toUpperCase();

        Logger.prompt("Title");
        String title = scanner.nextLine();

        Logger.prompt("Author");
        String author = scanner.nextLine();

        Logger.prompt("Genre");
        Genre genre = Genre.fromString(scanner.nextLine());

        Logger.prompt("Duration (seconds)");
        int durationSeconds = readInt();
        Duration duration = Duration.ofSeconds(durationSeconds);

        Logger.prompt("Category");
        Category category = Category.fromString(scanner.nextLine());

        Logger.prompt("Year");
        int yearOfPublication = readInt();

        switch (type) {
            case "S" -> catalogueManager.addMedia(new Song(title, author, genre, duration, category, yearOfPublication));
            case "P" -> catalogueManager.addMedia(new Podcast(title, author, genre, duration, category, yearOfPublication));
            case "A" -> catalogueManager.addMedia(new AudioBook(title, author, genre, duration, category, yearOfPublication));
            case "B" -> catalogueManager.addMedia(new Album(title, author, genre, duration, category, yearOfPublication));
            case "L" -> catalogueManager.addMedia(new Playlist(title, author, genre, category, yearOfPublication));
            default ->  Logger.warning("Invalid option. Please try again.");
        }
    }

    private void handleRemoveItem() {
        Logger.prompt("Media UUID");
        String mediaId = scanner.nextLine();
        catalogueManager.removeMedia(mediaId);
    }

    private void handleSearch() {
        Logger.prompt("Search Query");
        String query = scanner.nextLine();

        List<Media> mediaItems = catalogueManager.searchByAttribute(query);

        if (mediaItems.isEmpty()) {
            Logger.warning("No media items found matching search query " + query);

            return;
        }

        mediaItems.forEach(Logger::info);
    }

    private void createPlaylist() {
        Logger.prompt("Title");
        String title = scanner.nextLine();

        Logger.prompt("Author");
        String author = scanner.nextLine();

        Logger.prompt("Genre");
        Genre genre = Genre.fromString(scanner.nextLine());

        Logger.prompt("Category");
        Category category = Category.fromString(scanner.nextLine());

        Logger.prompt("Year of Publication");
        int yearOfPublication = readInt();

        Playlist playlist = new Playlist(title, author, genre, category, yearOfPublication);

        catalogueManager.createPlaylist(playlist);
    }

    private void handleExit() {
        Logger.prompt("Save before exit? [Y] Yes [N] No): ");

        if (scanner.nextLine().equalsIgnoreCase("y")) {
            catalogueManager.saveCatalogue();
        }
    }

    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
