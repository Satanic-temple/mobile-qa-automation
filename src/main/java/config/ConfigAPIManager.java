package config;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigAPIManager {
	//private static final String APIDATA_FILE = "config/api-config.properties";
	private static final String API_DATA_FILE = "/src/main/resources/config/api-config.properties";
	private static final Properties properties = new Properties();
    private static final ThreadLocal<Properties> props = ThreadLocal.withInitial(Properties::new);
	   static {
	       try {
	           try (FileInputStream file = new FileInputStream(System.getProperty("user.dir") + File.separator + API_DATA_FILE)) {
	               properties.load(file);
	           }
	       } catch (IOException e) {
	           throw new RuntimeException("Failed to load configuration file.");
	       }
	   }
	   public static String getProperty(String key) {
	       return properties.getProperty(key);
	   }

       public static String require(String key) {
           String value = get(key);
           if (value == null || value.isBlank()) {
               value = getProperty(key);
           }
           if (value == null || value.isBlank()) {
               throw new IllegalStateException("Missing required config value for key: " + key);
           }
           return value;
       }

    public static void set(String key, String value) {
        props.get().setProperty(key, value);
    }

    public static String get(String key) {
        return props.get().getProperty(key);
    }

    public static void clear() {
        props.remove();
    }
}