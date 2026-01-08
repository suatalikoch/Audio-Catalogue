package services;

import utils.Logger;

import java.io.*;

public class BinaryFileManager extends FileManager {
    public static <T> void saveToFile(String filePath, T object) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(object);
            Logger.info(object.getClass().getSimpleName() + " successfully saved to file " + filePath);
        } catch (IOException e) {
            Logger.error(e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> T loadFromFile(String filePath) {
        File file = new File(filePath);

        if (!file.exists()) {
            Logger.warning("File not found " + file.getName());

            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            T object = (T) ois.readObject();
            Logger.info(object.getClass().getSimpleName() + " successfully read from file " + filePath);

            return object;
        } catch (IOException | ClassNotFoundException e) {
            Logger.error(e.getMessage());

            return null;
        }
    }
}
