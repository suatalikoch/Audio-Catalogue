package models;

public enum Genre {
    ROCK,
    POP,
    JAZZ,
    EDUCATION,
    THRILLER,
    UNCATEGORIZED;

    public static Genre fromString(String value) {
        if (value == null || value.isBlank()) {
            return UNCATEGORIZED;
        }

        try {
            return Genre.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNCATEGORIZED;
        }
    }
}
