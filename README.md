# Audio Catalogue Manager

A console-based Java application for managing a personal library of songs, podcasts, and audiobooks. This project demonstrates Object-Oriented Programming (OOP) principles, file persistence, and a clean separation of concerns.

## 📌 Features

* **Media Management:** Add, remove, and list various media types (`Song`, `Podcast`, `AudioBook`, `Album`).
* **Playlists:** Create playlists and organize media items into them.
* **Search & Filter:** Find items by Title, Author, Genre, Category, or Duration.
* **Persistence:** Automatically saves and loads the catalog and playlists to binary files (`.dat`), so data isn't lost on exit.
* **Custom UI:** Interactive command-line interface with color-coded logs (Info, Warning, Error).

## 🛠️ Tech Stack

* **Language:** Java 17+ (Uses modern Switch expressions, Streams, and Lambda functions).
* **Storage:** Java Binary Serialization (`ObjectOutputStream`).
* **No External Libraries:** Built using only the standard Java JDK.

## 📂 Project Structure

The project follows a standard layered architecture:

* `src/models` - Data classes (`Media`, `Song`, `Podcast`) and Enums (`Genre`, `Category`).
* `src/services` - Business logic (`CatalogueManager`) and File I/O (`BinaryFileManager`).
* `src/ui` - User interaction handling (`CommandLineInterface`).
* `src/utils` - Helper classes (`Logger` for color-coded console output).
* `src/data` - Auto-generated folder where `.dat` save files are stored.

## 📖 Usage Guide

* When the app starts, use the number keys to navigate the menu:
* Media: Add new items or search the existing library.
* Catalogue: Manually trigger save/load operations.
* Playlist: Create new playlists or modify existing ones.
* Tip: Playlists are selected by their index number (1, 2, 3...) for easier access.

## 💡 Key Design Decisions
* **Polymorphism:** All items extend the abstract Media class, allowing the Catalog to store Songs and Podcasts in the same list.
* **UUIDs:** Every item gets a unique ID on creation to prevent collisions between items with the same name.
* **Dynamic Duration:** Album and Playlist durations are calculated on-the-fly based on their contents, ensuring the time is always accurate.

## 🔮 Future Improvements

* Switch from Binary Serialization to JSON storage for better readability.
* Add a "Play" feature to simulate media playback.
* Implement specific sorting algorithms (e.g., QuickSort) for larger datasets.
