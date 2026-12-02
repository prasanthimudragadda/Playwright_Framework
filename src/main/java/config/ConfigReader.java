package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    static Properties prop = new Properties();
    static {
        try (FileInputStream file = new FileInputStream("src/test/resources/config.properties")){
            prop.load(file);

        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties", e);

        }
    }
    public static String get(String key){
        String commandLineValue = System.getProperty(key);
        if(commandLineValue!=null){
            return commandLineValue;
        }
        return prop.getProperty(key);
    }
}
