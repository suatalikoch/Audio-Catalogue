package utils;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static final String RESET = "\033[0m";
    private static final String RED = "\033[0;31m";
    private static final String BLUE = "\033[0;34m";
    private static final String YELLOW = "\033[0;33m";
    private static final String CYAN = "\033[0;36m";

    private static final DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss");

    private Logger() {}

    public static void info(Object object) {
        System.out.println(getTimestamp() + BLUE + "[INFO] " + object + RESET);
    }

    public static void warning(Object object) {
        System.out.println(getTimestamp() + YELLOW + "[WARN] " + object + RESET);
    }

    public static void error(Object object) {
        System.out.println(getTimestamp() + RED + "[ERROR] " + object + RESET);
    }

    public static void prompt(Object object) {
        System.out.print(getTimestamp() + CYAN + "[INPT] " + object + ": " + RESET);
    }

    private static String getTimestamp() {
        return "[" + LocalTime.now().format(timeFormat) + "] ";
    }
}
