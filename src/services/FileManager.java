package services;

import utils.Logger;

import java.io.File;
import java.nio.file.FileSystems;

public abstract class FileManager {
    public static final String SEPARATOR = FileSystems.getDefault().getSeparator();
    public static final String PROJECT_DIR = System.getProperty("user.dir");
    public static final String DATA_DIR = PROJECT_DIR + SEPARATOR + "data";
    public static final String CATALOGUE_FILE = DATA_DIR + SEPARATOR + "catalogue.dat";
    public static final String PLAYLISTS_FILE = DATA_DIR + SEPARATOR + "playlists.dat";

    static {
        File dataDir = new File(DATA_DIR);
        boolean isCreated = false;

        if (!dataDir.exists()) {
            isCreated = dataDir.mkdir();
        }

        if (isCreated) {
            Logger.info("Successfully created directory " + DATA_DIR);
        }
    }
}
