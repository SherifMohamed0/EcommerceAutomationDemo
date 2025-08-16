package config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();
    private static final InputStream CONFIG_FILE = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");

    static {
        loadProperties();
    }
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static void loadProperties()
    {
        try {
            properties.load(CONFIG_FILE);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
