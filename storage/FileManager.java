package storage;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;

public class FileManager {
    public synchronized void saveObject(String fileName, Object object) {
        File file = new File(fileName);
        try (ObjectOutputStream out = new ObjectOutputStream(
            new BufferedOutputStream(new FileOutputStream(file)))) {
            out.writeObject(object);
        } catch (IOException ex) {
            throw new RuntimeException("Failed to write file: " + fileName, ex);
        }
    }

    @SuppressWarnings("unchecked")
    public synchronized <T> T loadObject(String fileName, T fallbackValue) {
        File file = new File(fileName);
        if (!file.exists()) {
            return fallbackValue;
        }

        try (ObjectInputStream in = new ObjectInputStream(
            new BufferedInputStream(new FileInputStream(file)))) {
            Object loaded = in.readObject();
            return (T) loaded;
        } catch (StreamCorruptedException ex) {
            return fallbackValue;
        } catch (InvalidClassException ex) {
            return fallbackValue;
        } catch (ClassNotFoundException ex) {
            return fallbackValue;
        } catch (IOException ex) {
            return fallbackValue;
        }
    }
}
