package config;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static ConfigReader configReader = null;
    //private static final String DATA_FILE = "config/data.properties";
    private static final String DATA_FILE = "/src/main/resources/config/data.properties";
    private Properties properties;
    private Properties apiProperties;

    private ConfigReader() {}

    public static ConfigReader getInstance() {
        if(configReader == null) {
            configReader = new ConfigReader();
            configReader.loadConfigFile();
        }
        return configReader;
    }

    public static String getConfigProperty(String propertyName) {
        return getInstance().properties.getProperty(propertyName);
    }

    public static void setAppNameProperty(String appName) {
        getInstance().properties.setProperty("test.app",appName);
    }


    private void loadConfigFile() {
        properties = new Properties();
        try {
            FileInputStream fis;
            fis = new FileInputStream(System.getProperty("user.dir") + File.separator + DATA_FILE);
            properties.load(fis);
        } catch (IOException e) {
            System.err.println("failed to load config file : " + e);
        }
    }

}
