package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    static {
        try {
            FileInputStream file = new FileInputStream("src/test/resources/config.properties");
            properties = new Properties();
            properties.load(file);
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties file");
        }
    }

    public static String get(String key) {
        // -Dkey=value on the command line overrides the file, e.g. -Dheadless=true in CI.
        return System.getProperty(key, properties.getProperty(key));
    }
}