package models;

public enum Category {
    ALBUM,
    AUDIOBOOK,
    PODCAST,
    SONG,
    PLAYLIST,
    UNCATEGORIZED;

    public static Category fromString(String value) {
        if (value == null || value.isBlank()) {
            return UNCATEGORIZED;
        }

        try {
            return Category.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNCATEGORIZED;
        }
    }
}
