package store.veli.Utils;


import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

/**
 * Reads configuration values from the config.properties file.
 * Used for framework settings such as URLs, credentials, waits.
 */
public class ConfigReader {

    // Reads configuration values by key from file
    private static String read(String key) {
        Properties properties = new Properties();
        try {
            InputStream inputStream = Files.newInputStream(Paths.get("config.properties"));
            properties.load(inputStream);
        } catch (IOException e) {
            System.out.println("config.properties file loading error " + e.getMessage());
        }
        return properties.getProperty(key);
    }


    // Returns configuration value by key
    public static String get(String key) {
        return read(key);
    }

    // Parses the string value from read(key) into a Long object
    public static Long getLong(String key) {
        return Long.parseLong(read(key));
    }


}


