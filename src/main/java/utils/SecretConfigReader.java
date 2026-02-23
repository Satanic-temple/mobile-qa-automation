package utils;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class SecretConfigReader {
    private static final Properties props = new Properties();
    private static boolean usingFile = false;

    static {
        String configPath = System.getenv("SECURE_FILES_DOWNLOAD_PATH");

//        if (configPath == null || configPath.isEmpty()) {
//            configPath="cicd/secure_files/mongodb_creds.config";
//        }

        if (configPath != null && !configPath.isEmpty()) {
            try (InputStream input = new FileInputStream(configPath)) {
                props.load(input);
                usingFile = true;
                System.out.println("Loaded config from file: " + configPath);
            } catch (Exception e) {
                throw new RuntimeException("Failed to load config file: " + configPath, e);
            }
        } else {
            System.out.println("CONFIG_PATH not set — falling back to local environment variables.");
        }
    }

    public static String get(String key) {
        if (usingFile) {
            String value = props.getProperty(key);
            if (value == null) {
                throw new RuntimeException("Key '" + key + "' not found in config file.");
            }
            return value;
        } else {
            String value = System.getenv(key);
            if (value == null) {
                throw new RuntimeException("Environment variable '" + key + "' not set.");
            }
            return value;
        }
    }
}